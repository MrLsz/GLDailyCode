# Leetcode 559 N 叉树的最大深度

| 信息 | 内容 |
|------|------|
| 题号 | 559 |
| 题目 | N 叉树的最大深度（Maximum Depth of N-ary Tree） |
| 难度 | Easy |
| 分类 | tree |
| 链接 | https://leetcode.cn/problems/maximum-depth-of-n-ary-tree/ |
| 实现 | [Leetcode_559.java](../../code/src/main/java/gldailycode/tree/Leetcode_559.java) |

## Description

给定一个 N 叉树，找到它的最大深度。最大深度是从根节点到最远叶子节点的最长路径上的节点总数。

N 叉树输入按层序遍历序列化，每组子节点由 `null` 值分隔。

**示例**：

- `root = [1,null,3,2,4,null,5,6]` → `3`
- `root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]` → `5`

**约束**：节点总数在 `[0, 10^4]` 内，树的最大深度不超过 `1000`。

## Approach

后序递归（自底向上），与二叉树求最大深度完全同构，只是把「左右两棵子树」推广成「children 列表」。

1. **空节点**：`root == null` 直接返回 `0`，这是递归终止条件，也保证叶子节点（children 为空）返回 `0 + 1 = 1`；
2. **遍历孩子列表**：用变量 `childrenMaxDepth` 记录所有孩子深度的最大值，逐个 `Math.max` 打擂；
3. **返回当前深度**：`childrenMaxDepth + 1`，把自身这一层加上去。

```java
public int maxDepth(Node root) {
    if (root == null) {
        return 0;
    }

    int childrenMaxDepth = 0;
    if (root.children != null) {
        for (int index = 0; index < root.children.size(); index++) {
            childrenMaxDepth = Math.max(childrenMaxDepth, maxDepth(root.children.get(index)));
        }
    }

    return childrenMaxDepth + 1;
}
```

**复杂度**：时间 O(n)（每个节点访问一次）；空间 O(h)（h 为树高，递归栈深度，最坏退化为链表时 O(n)）。

## Key Points

1. **是 #104 的推广**：#104 二叉树最大深度是 `Math.max(左, 右) + 1`，本题把「固定两个分支」换成「遍历 children 列表」，骨架一致，只是 `max` 从两路比较变成多路打擂。
2. **children 判空不能省**：叶子节点（或空树序列化）的 `children` 可能是 `null`，直接 `.size()` 会 NPE，所以先 `root.children != null` 再遍历。判空后 `childrenMaxDepth` 保持 0，叶子节点正确返回 1。
3. **叶子节点深度自洽**：空列表 → `childrenMaxDepth` 仍为 0 → 返回 1，与「叶子节点深度为 1」的定义一致。
4. **自底向上后序范式**：先递归完所有孩子拿到汇总结果，再处理当前节点，是「深度 / 高度」类问题的统一套路。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #104 | 二叉树的最大深度 | 固定左右两分支，`max(左, 右) + 1`，是本题的二叉树特例 |
| #111 | 二叉树的最小深度 | 取 min 替代 max，且需处理单子节点特殊情况 |
| #543 | 二叉树的直径 | 在求深度的同时维护全局最大路径和 |
