# Leetcode 112 - 路径总和

| 难度 | 链接 | 类别 | 关联题目 |
|------|------|------|----------|
| Easy | [112. 路径总和](https://leetcode.cn/problems/path-sum/) | Tree | #113 / #129 / #257 |

---

## 题目描述

给你二叉树的根节点 `root` 和一个表示目标和的整数 `targetSum`。判断该树中是否存在**根节点到叶子节点**的路径，这条路径上所有节点值相加等于目标和 `targetSum`。如果存在，返回 `true`；否则，返回 `false`。

**叶子节点**是指没有子节点的节点。

**示例 1**：

```
输入：root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22
输出：true
解释：等于目标和的根节点到叶节点路径如上图所示（5→4→11→2）。
```

**示例 2**：

```
输入：root = [1,2,3], targetSum = 5
输出：false
解释：树中存在两条根节点到叶子节点的路径：
(1 → 2)：和为 3
(1 → 3)：和为 4
不存在和为 5 的路径。
```

**约束**：

- 树中节点数目范围是 `[0, 5000]`
- `-1000 <= Node.val <= 1000`
- `-1000 <= targetSum <= 1000`

## 解题思路

### 自顶向下携带：路径状态放参数里

这题的递归形态和你前几天做的 #104 / #110 / #543 是**两大流派**里的另一派：

| 流派 | 信息流向 | 代表题 |
|------|----------|--------|
| 自底向上汇总 | 子树把**高度/平衡信息**用返回值交给父节点 | #104 / #110 / #543 |
| 自顶向下携带 | 父节点把**路径状态**放进参数传给子节点 | 本题 / #257 / #113 |

路径和是「从根走到当前节点」的累积量，天然是自顶向下的——所以用参数 `currentValue` 一路累加下去，每个节点拿到的是「根到自己」的和，不需要全局变量，也不需要回溯。

递归三段式：

1. **空节点**：返回 `false`（空树没有根到叶路径，这条路径不存在）；
2. **叶子节点**（左右子树都为空）：路径走完了，判断 `newCurrentValue == targetSum`；
3. **非叶子**：只要左右任何一侧找到满足条件的路径就返回 `true`（`||` 短路）。

以示例 2 `root = [1,2,3], targetSum = 5` 为例：节点 1 累加得 1（非叶子，继续下探）→ 节点 2 累加得 3（叶子，3 ≠ 5，false）→ 节点 3 累加得 4（叶子，4 ≠ 5，false）→ 两侧都 false，返回 `false`。

## 代码实现

```java
package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_112 {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return traversal(root, 0, targetSum);
    }

    public boolean traversal(TreeNode node, int currentValue, int targetSum) {
        if (node == null) {
            return false;
        }

        int newCurrentValue = node.val + currentValue;
        if (node.left == null && node.right == null) {
            return newCurrentValue == targetSum;
        }

        return traversal(node.left, newCurrentValue, targetSum) || traversal(node.right, newCurrentValue, targetSum);
    }
}
```

**复杂度**：时间 O(n)（每个节点访问一次）；空间 O(h)（递归栈深度 = 树高，最坏 O(n)）。

## 关键点

1. **判断必须落在叶子节点上，中途相等不能提前返回 true**——这是本题最大的坑。路径定义为「根到**叶**」，比如 `root = [1,2], targetSum = 1`：走到节点 1 时和已经是 1，但 1 不是叶子（下面还挂着 2），整条路径的和是 3，必须返回 `false`。所以「`newCurrentValue == targetSum`」只能写在 `node.left == null && node.right == null` 分支里。
2. **`root == null` 返回 `false` 是本题的正确语义**——空树没有任何根到叶路径。对比 #101：空树是「对称的」返回 `true`。同类判断在不同题里语义相反，由题目定义决定，不要形成肌肉记忆。
3. **`currentValue` 是向下传递的累积量，天然不需要回溯**——因为 int 是值传递，每层递归拿到的是自己的副本，向上返回时父层的值不受影响。到 #113 需要收集路径本身（List 是引用传递）时，就必须显式回溯了。
4. **`||` 短路白拿一次剪枝**：左子树找到路径后右子树根本不会递归。写 `traversal(left) | traversal(right)`（位或）会丢失这个优化。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #113 | 路径总和 II | 不只判断，要**收集所有满足路径**——List 引用传递，必须显式回溯 |
| #129 | 求根节点到叶节点数字之和 | 同款自顶向下携带，累积量从「和」换成「拼接数字」（`cur * 10 + val`） |
| #257 | 二叉树的所有路径 | 收集全部根到叶路径字符串，#113 的热身题 |
| #104 | 二叉树的最大深度 | 自底向上流派的对照：返回值携带子树信息 |
