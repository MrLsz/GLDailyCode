# Leetcode 572 - 另一棵树的子树

| 难度 | 链接 | 类别 | 关联题目 |
|------|------|------|----------|
| Easy | [572. 另一棵树的子树](https://leetcode.cn/problems/subtree-of-another-tree/) | Tree | #100 / #101 / #1367 |

---

## 题目描述

给你两棵二叉树 `root` 和 `subRoot`。检验 `root` 中是否包含和 `subRoot` 具有相同结构和节点值的子树。如果存在，返回 `true`；否则，返回 `false`。

二叉树 `tree` 的一棵**子树**包括 `tree` 的某个节点和这个节点的所有后代节点。`tree` 也可以看做它自身的一棵子树。

**示例 1**：

```
输入：root = [3,4,5,1,2], subRoot = [4,1,2]
输出：true
```

**示例 2**：

```
输入：root = [3,4,5,1,2,null,null,null,null,0], subRoot = [4,1,2]
输出：false
```

**约束**：

- `root` 树上的节点个数范围是 `[1, 2000]`
- `subRoot` 树上的节点个数范围是 `[1, 1000]`
- `-10^4 <= root.val <= 10^4`
- `-10^4 <= subRoot.val <= 10^4`

## 解题思路

### 双递归分工：一个找起点，一个做比对

这题的本质是两层问题的叠加：

1. **枚举起点**：在 `root` 里逐个查看每个节点——「以你为根，能和 `subRoot` 完全一样吗？」
2. **同步比对**：对每个候选起点，两棵树**同时**往下走，逐节点比较结构和值。

所以代码天然拆成两个递归函数，各司其职：

- `traversal(node, targetNode)`：在 `root` 中遍历。当前节点值与 `subRoot` 根值相等时，才值得发起一次完整比对（`dfs`）；不等或在比对中失败，就继续向左右子树找。
- `dfs(node, subNode)`：判断「以这两个节点为根的两棵树是否完全相同」——这就是 **#100 相同的树**的原题逻辑：双 null → true，单 null → false，都非空则值相等且左右子树同时相同。

两层用 `||` 连接：任何一个起点匹配成功即为 `true`。

以示例 2 为例：`traversal` 走到节点 4（值等于 subRoot 根 4）→ `dfs` 同步比对：4=4、1=1、2=2，但 subRoot 的 2 有左孩子 0，root 的 2 是叶子 → false → 回到 `traversal` 继续找 → 节点 5、1、2 的值都不等于 4 → 全部失败，返回 `false`。这个用例专门考察「**值相等但结构不同**」的情况。

## 代码实现

```java
package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_572 {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null || subRoot == null) {
            return false;
        }
        return traversal(root, subRoot);
    }

    private boolean traversal(TreeNode node, TreeNode targetNode) {
        if (node == null) {
            return false;
        }

        if (node.val == targetNode.val && dfs(node, targetNode)) {
            return true;
        }

        return traversal(node.left, targetNode) || traversal(node.right, targetNode);
    }

    private boolean dfs(TreeNode node, TreeNode subNode) {
        if (node == null && subNode == null) {
            return true;
        }

        if (node == null || subNode == null) {
            return false;
        }

        return node.val == subNode.val && dfs(node.left, subNode.left) && dfs(node.right, subNode.right);
    }
}
```

**复杂度**：时间 O(m × n)（root 有 m 个节点，每个节点最坏发起一次 O(n) 的比对）；空间 O(h)（递归栈，最坏 O(m)）。

## 关键点

1. **两个递归必须分开写，不能合并**——`traversal` 的递归是「沿 root 下探找起点」，`dfs` 的递归是「两棵树同步下移比对」，两者的移动规则完全不同（一个只动 root 侧，一个两边同时动）。混写在一个函数里，`node.left` 到底是「找下一个起点」还是「比对左孩子」就无法区分了。
2. **`dfs` 的判断顺序：双 null 在前，单 null 在后**——和 #101 的镜像比较是同一个模式。双 null 返回 `true` 是比对成立的终点（都走完了）；若把单 null 判断放前面，双 null 也会命中「有一个为 null」而错判为 false。
3. **`node.val == targetNode.val` 只是预筛，不是结论**——值相等只说明「值得一比」，结构必须靠 `dfs` 全量确认。示例 2 就是专门卡这一点：root 里有个值为 4 的节点，但下面的结构和 subRoot 不同。反过来写 `if (dfs(node, targetNode))` 不加预筛也能过，只是每个节点都要发起 O(n) 比对，慢一个常数档。
4. **`root == null` 返回 `false` 本题正确**——约束保证 subRoot 非空，空 root 自然不含任何非空子树。注意这题不涉及「空树语义争议」：比的是结构存在性，不是性质判断（对照 #101 空树对称返回 true）。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #100 | 相同的树 | 本题的 `dfs` 就是它的原题实现，先做它再回来 |
| #101 | 对称二叉树 | 同款「双指针同步下移」，比较方向从同侧换成镜像交叉 |
| #1367 | 二叉树中的链表 | 同款「枚举起点 + 逐节点匹配」套路，数据结构从树换成链表 |
| #104 | 二叉树的最大深度 | 自底向上流派的代表，与本题自顶向下匹配对照 |
