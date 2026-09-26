# Leetcode-437-路径总和III

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [路径总和 III](https://leetcode.cn/problems/path-sum-iii/) |
| 类别 | Tree |
| 关联题目 | #560 和为 K 的子数组、#112 路径总和、#113 路径总和 II |

---

## 题目描述

给定一个二叉树的根节点 `root` 和一个整数 `targetSum`，求该二叉树里节点值之和等于 `targetSum` 的「路径」的数目。

路径不需要从根节点开始，也不需要在叶子节点结束，但是路径方向必须是向下的（只能从父节点到子节点）。

示例：

```
输入: root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8
输出: 3
解释: 和等于 8 的路径有 3 条：5 -> 3、5 -> 2 -> 1、-3 -> 11
```

```
输入: root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
输出: 3
```

约束：

- 二叉树的节点个数的范围是 `[0, 1000]`
- `-10^9 <= Node.val <= 10^9`
- `-1000 <= targetSum <= 1000`

## 解题思路

### 前缀和思想

这道题的难点在于路径「既可以从任意节点开始，又可以在任意节点结束」，不能像普通树题那样从根一路往下固定起点。直接暴力做法是「对每个节点都向下遍历一遍、累加判断」，复杂度 O(n²)，会超时。

前缀和把问题拆成一个减法：**任意一段向下的路径和，等于「两个节点到根的前缀和」之差**。

沿着某条从根往下的链，把每个节点到根的累计和记下来，就是前缀和 `prefix`。假设当前节点到根的累计和是 `currentSum`，那么「当前节点到它某个祖先」这段路径的和可以写成：

```
路径和 = currentSum - prefix(祖先)
```

我们要找路径和等于 `targetSum` 的路径，代入就是：

```
currentSum - prefix(祖先) = targetSum
→  prefix(祖先) = currentSum - targetSum
```

所以问题变成：**走到当前节点时，统计「祖先前缀和等于 `currentSum - targetSum`」的节点有多少个**。这些祖先的每一个，都能和当前节点组成一条和为 `targetSum` 的路径。

下面用示例 1 的树（`targetSum = 8`）把这套减法画出来——每个节点标了「值 / 从根到它的前缀和」，三条答案路径用红色粗边高亮：

![437 前缀和路径图](images/Leetcode-437-前缀和路径图.png)

看图注意两点：三个红色终点（节点 3、1、11）的前缀和都是 18，所以查 `18 - 8 = 10` 查到的都是同一个黄色根节点（prefix = 10）；而「路径和 = 18 - 10 = 8」减掉的正是路径起点之前的那个节点（根 10）的前缀和——这就是公式里「祖先」的含义：**不是路径的起点，而是起点再往上一层、用来被减掉的那截前缀**。

### 为什么用 Map 存前缀和

因为我们要「边走边查祖先的前缀和」，所以用一个哈希表记录「前缀和 → 出现次数」。查询 `currentSum - targetSum` 是否出现过、出现过几次，都是 O(1)。

value 存的是「出现次数」而不是布尔值，是因为树里可能存在多个节点拥有相同的前缀和——比如同一条链上有若干个节点的累计和恰好相同，那么当前节点就能和它们中的每一个都组成一条合法路径，需要把次数全部累加上。

### 为什么 key 用 Long

节点值范围是 `±10^9`，一条链最多 1000 个节点，累加起来的绝对值可能超过 `10^9 × 1000 = 10^12`，远超 `int` 的上限 `2^31 ≈ 2.1×10^9`。如果用 `int` 存前缀和，累加过程会溢出成负数，导致 `currentSum - targetSum` 的判断完全错误。所以前缀和必须用 `long` 类型存储。

### 为什么先放入 (0, 1)

在开始 DFS 之前，先把 `(0, 1)` 放进 Map，表示「空前缀和出现过一次」。它的作用是处理「路径从根节点开始」的情况：当某条路径的起点正好是根，前缀和的「祖先」就是空节点（前缀和 0），此时 `currentSum - targetSum == 0` 才查得到。

举例：`root = [8]`，`targetSum = 8`。走到根节点时 `currentSum = 8`，要查 `8 - 8 = 0`。如果 Map 里没有 `0`，这条「根自己」的路径就被漏掉了。放进 `(0, 1)` 后，`getOrDefault(0)` 返回 1，正确计入。

### 为什么回溯时要撤销

前缀和 Map 记录的是「从根到当前节点这一条链」上的状态，它是在 DFS 过程中全局共享、实时增删的。

当递归进入左子树时，会把左子树路径上的前缀和逐个加进 Map；如果返回时不清掉，这些前缀和就会残留，污染右子树的查询——因为右子树的「祖先」根本不包括左子树里那些节点。

所以离开一个节点之前，必须把「当前节点的前缀和」从 Map 里减 1（撤销贡献），保证 Map 始终只反映「当前正在走的这条链」。这就是典型的 DFS 回溯。

## 代码实现

```java
public class Leetcode_437 {
    public int pathSum(TreeNode root, int targetSum) {
        // 前缀和 -> 出现次数；先放入 (0, 1)，表示「从根到当前节点的整段路径和」恰好等于 targetSum 的情况
        Map<Long, Integer> prefixSumCount = new HashMap<>();
        prefixSumCount.put(0L, 1);

        return dfs(root, 0L, targetSum, prefixSumCount);
    }

    private int dfs(TreeNode node, long currentSum, int targetSum, Map<Long, Integer> prefixSumCount) {
        if (node == null) {
            return 0;
        }

        currentSum += node.val;
        // 若存在前缀和 currentSum - targetSum，说明「当前节点到某个祖先」这段路径和等于 targetSum
        int count = prefixSumCount.getOrDefault(currentSum - targetSum, 0);
        prefixSumCount.put(currentSum, prefixSumCount.getOrDefault(currentSum, 0) + 1);

        count += dfs(node.left, currentSum, targetSum, prefixSumCount);
        count += dfs(node.right, currentSum, targetSum, prefixSumCount);

        // 回溯：离开当前节点，撤销它对前缀和的贡献，避免污染兄弟分支
        prefixSumCount.put(currentSum, prefixSumCount.get(currentSum) - 1);
        return count;
    }
}
```

复杂度：时间 O(n)（每个节点访问一次，Map 的查询与更新都是 O(1)）；空间 O(n)（前缀和 Map 最多存 O(n) 个不同的和，递归栈深度 O(h)，最坏链状树为 O(n)）。

## 关键点

1. **核心公式是 `prefix(祖先) = currentSum - targetSum`**：把「找路径」转成「查祖先前缀和」，是前缀和解法的灵魂。走到一个节点，只需在 Map 里查 `currentSum - targetSum` 出现过几次。
2. **Map 的 value 是次数不是布尔**：同一条链上可能有多个祖先前缀和相同，每一个都能组成一条合法路径，必须累加全部次数，不能只算一次。
3. **前缀和必须用 `long`**：节点值 `±10^9`、链长上千，`int` 累加必溢出，这是本题最容易踩的坑。
4. **初始 `(0, 1)` 不能省**：它兜住「路径从根节点开始」的场景，没有它整段从根出发的合法路径会被漏计。
5. **回溯撤销是正确性保证**：Map 是「当前链」的实时状态，进入子树前加、离开子树后减，才能避免左子树的状态污染右子树的统计。
6. **一条 DFS 就搞定**：对比朴素「对每个节点向下遍历」的 O(n²) 做法，前缀和把时间压到 O(n)，关键就在于用哈希表把「找某个祖先」从线性扫描变成 O(1) 查询。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #560 | 和为 K 的子数组 | 一维数组版前缀和，核心公式 `prefix[j] - prefix[i-1] = k` 与本题完全同构，只是数据从树链换成了数组 |
| #112 | 路径总和 | 路径被限定为「从根到叶子」，是本题的一个特例，只需一次普通 DFS 判断存在性 |
| #113 | 路径总和 II | 要求输出所有「根到叶」的合法路径，需要回溯收集具体节点序列而非只计数 |
