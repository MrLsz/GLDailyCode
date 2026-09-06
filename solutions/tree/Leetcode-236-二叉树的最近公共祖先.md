# Leetcode 236 二叉树的最近公共祖先

| 信息 | 内容 |
|------|------|
| 题号 | 236 |
| 题目 | 二叉树的最近公共祖先（Lowest Common Ancestor of a Binary Tree） |
| 难度 | Medium |
| 分类 | tree |
| 链接 | https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree/ |
| 实现 | [Leetcode_236.java](../../code/src/main/java/gldailycode/tree/Leetcode_236.java) |

## Description

给定一棵二叉树，以及树中的两个节点 `p` 和 `q`，找到它们的**最近公共祖先**（LCA）。最近公共祖先定义为：同时是 `p` 和 `q` 的祖先、且深度最大的节点（节点可以是自己的祖先）。

**示例**：`[3,5,1,6,2,0,8,null,null,7,4]`，p=5, q=1 → 输出 `3`；p=5, q=4 → 输出 `5`（祖先可以是自身）。

## Approach

后序递归——经典「**自底向上汇总命中信息**」模型。

核心思想：递归函数的语义是「在这棵子树里找 p 或 q，**找到了就把命中的节点原样上抛，找不到抛 null**」。后序收集左右子树的命中情况，天然汇聚出三种局面：

1. 左右**各命中一个** → 当前节点就是 LCA（p、q 分居两侧）；
2. **只有一侧命中** → LCA 还在更上层，把命中结果继续上抛；
3. 当前节点**就是 p 或 q** → 直接上抛自己，不再往下找（覆盖了「p 是 q 的祖先」的情形，如示例 p=5, q=4 → 返回 5）。

```java
public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
    return traversal(root, p, q);
}

private TreeNode traversal(TreeNode node, TreeNode p, TreeNode q) {
    if (node == null) {
        return null;
    }
    // 命中目标节点：直接上抛（包含 p 是 q 祖先的情形）
    if (node == p || node == q) {
        return node;
    }
    TreeNode leftNode = traversal(node.left, p, q);
    TreeNode rightNode = traversal(node.right, p, q);
    // 左右各命中一个：当前节点就是最近公共祖先
    if (leftNode != null && rightNode != null) {
        return node;
    }
    // 只有一侧命中：把命中结果继续上抛
    return leftNode != null ? leftNode : rightNode;
}
```

**复杂度**：时间 O(n)（每个节点访问一次）；空间 O(h)（递归栈，最坏 O(n)）。

## Key Points

1. **返回值语义是本题精髓**：递归返回的既可能是「p 或 q 本身」，也可能是「已确定的 LCA」——两者都是「子树里有答案」的信号，上抛逻辑统一为「非 null 就继续传」。理解了这一点，`if (leftNode != null && rightNode != null)` 和末尾的三目表达式就是水到渠成。
2. **命中即返回、不再下探的正确性**：`node == p` 时直接返回 `node`，不需要确认 q 是否在 p 子树里——因为「p 是 q 的祖先」时答案就是 p；「q 在别处」时这个命中会被上层与另一侧命中配对。两个分支恰好都被覆盖。
3. **`==` 比较的是引用不是值**：LeetCode 传入的 p、q 是树中真实节点，用 `node == p` 判命中是对的；如果误写成 `node.val == p.val`，遇到重复值会命中错误节点。题目保证「所有节点值唯一」是为了允许这种简化写法，但语义上引用比较更本质。
4. **为什么必须后序**：LCA 的判断依赖「左右子树各自的命中情况」，是子树信息向父节点汇总——这正是后序遍历的定义。与 #110（-1 哨兵）、#543（成员变量）同属「后序携带信息上抛」体系，本题携带的是一个节点引用。
5. **BST 版本题（#235）不需要后序**：BST 中 p、q 与当前节点的大小关系直接指出两者同侧还是分侧，一次从根往下的迭代即可 O(h)。普通二叉树没有这个信息，才需要全树后序搜索——对比记忆。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #235 | 二叉搜索树的最近公共祖先 | 利用 BST 有序性，从根迭代，O(h) |
| #110 | 平衡二叉树 | 同为后序汇总，携带的是高度 + 哨兵 |
| #572 | 另一棵树的子树 | 双递归分工 vs 本题单递归上抛 |
