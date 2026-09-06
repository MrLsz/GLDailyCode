# Leetcode 100 相同的树

| 信息 | 内容 |
|------|------|
| 题号 | 100 |
| 题目 | 相同的树（Same Tree） |
| 难度 | Easy |
| 分类 | tree |
| 链接 | https://leetcode.cn/problems/same-tree/ |
| 实现 | [Leetcode_100.java](../../code/src/main/java/gldailycode/tree/Leetcode_100.java) |

## Description

给你两棵二叉树的根节点 `p` 和 `q`，编写一个函数来检验这两棵树是否**相同**。如果两个树在结构上相同、并且节点具有相同的值，则认为它们是相同的。

**示例**：`p = [1,2,3]`, `q = [1,2,3]` → `true`；`p = [1,2]`, `q = [1,null,2]` → `false`（结构不同）。

## Approach

前序同步递归——两棵树同时下移，逐节点比对。

判断顺序三段式：

1. **双 null** → 都越过叶子，这一侧完全一致，返回 `true`（递归终止的基准情形）；
2. **单 null** → 结构不一致，返回 `false`；
3. **双非 null** → 当前值相等**且**左子树相同**且**右子树相同（前序：先比根，再递归两侧）。

```java
public boolean isSameTree(TreeNode p, TreeNode q) {
    if (p == null && q == null) {
        return true;
    }
    if (p == null || q == null) {
        return false;
    }
    return p.val == q.val
            && isSameTree(p.left, q.left)
            && isSameTree(p.right, q.right);
}
```

**复杂度**：时间 O(min(m, n))（结构不同会提前短路）；空间 O(min(h1, h2))（递归栈）。

## Key Points

1. **双 null 判断必须在单 null 之前**：`p == null && q == null` 若放在 `p == null || q == null` 之后就永远不会命中（单 null 的条件把双 null 也包含了，会错误返回 false）。这是与 #101 相同的三段式模板。
2. **与 #101 只差比较方向**：#101 对称二叉树比较的是**交叉**方向（`left.left ↔ right.right`），本题是**同侧**（`p.left ↔ q.left`）——两题代码骨架完全一致，改动点只有递归传参。#572 的 `dfs` 函数就是本题原样复用。
3. **短路特性省时间**：`&&` 链从左到右求值，`p.val == q.val` 不等时两侧递归都不会执行；这也是把值比较放在链首的原因。
4. **前序还是后序无所谓**：值比较只依赖当前节点，不依赖子树汇总结果，先比后比等价；写成后序（先递归再 `&&` 判断）结果相同，但前序写法更自然且能提前短路。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #101 | 对称二叉树 | 同骨架，比较方向改为交叉（镜像） |
| #572 | 另一棵树的子树 | 本题的 dfs 作为子程序被复用 |
| #236 | 二叉树的最近公共祖先 | 单递归上抛节点，信息汇总型对照 |
