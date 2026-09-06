# Leetcode 111 二叉树的最小深度

| 信息 | 内容 |
|------|------|
| 题号 | 111 |
| 题目 | 二叉树的最小深度（Minimum Depth of Binary Tree） |
| 难度 | Easy |
| 分类 | tree |
| 链接 | https://leetcode.cn/problems/minimum-depth-of-binary-tree/ |
| 实现 | [Leetcode_111.java](../../code/src/main/java/gldailycode/tree/Leetcode_111.java) |

## Description

给定一棵二叉树，找出其**最小深度**。最小深度是从根节点到**最近叶子节点**的最短路径上的节点数量。

**示例**：

- 输入：`root = [3,9,20,null,null,15,7]` → 输出：`2`（路径 3 → 9）
- 输入：`root = [2,null,3,null,4,null,5,null,6]` → 输出：`5`

## Approach

**自顶向下携带 + 成员变量维护全局最小**（与 #104 / #112 同一流派）。

思路：从根出发，携带当前深度 `depth` 下传；走到**叶子节点**（左右子都为空）时刷新全局最小值 `minDepth`。与 #104 求最大深度相反，这里取 `Math.min`。

```java
public int minDepth(TreeNode root) {
    if (root == null) {
        return 0;                       // 空树深度为 0
    }
    traversal(root, 1);                 // 根节点深度为 1
    return minDepth;
}

private void traversal(TreeNode node, int depth) {
    // 叶子节点：刷新最小深度
    if (node.left == null && node.right == null) {
        minDepth = Math.min(minDepth, depth);
        return;
    }
    if (node.left != null) {
        traversal(node.left, depth + 1);
    }
    if (node.right != null) {
        traversal(node.right, depth + 1);
    }
}
```

## Key Points

1. **「叶子节点」的判断是本题命门**：最小深度必须到**叶子**（左右子都为空）才算数。最大深度（#104）随手写 `Math.min(左深, 右深)` 也能过，但那是**侥幸**——一旦某棵子树为空，`min(左=0, 右=3)` 会错误地返回 0。反例就是示例 2：链状树 `[2,null,3,null,4,...]` 正确答案是 5，错误的 min 写法会返回 1（根的左子为空）。所以「叶子判断 + 递归前判空」这组搭配不可拆。
2. **`root == null` 返回 `0`**：空树深度按定义为 0。仓库里旧版曾写成 `-1`，是错的（LeetCode 官方定义）。
3. **根节点深度从 `1` 开始**：`traversal(root, 1)` 而不是 `0`——深度按「节点数量」计，单节点树深度为 1。
4. **两大流派对比**：本题用「自顶向下携带 + 成员变量」；也可以自底向上——但必须先判叶子再取 min（`左为空 → 1 + 右深`），这正是关键点 1 说的坑。两种写法等价 O(n)，选择看个人习惯；#112 / #543 用过同样的自顶向下 / 自底向上对照。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #104 | 二叉树的最大深度 | 同框架取 max，无叶子特判坑（min 才有） |
| #112 | 路径总和 | 同为自顶向下携带，叶子判等 |
| #559 | N 叉树的最大深度 | for-each 遍历 children 的推广版 |
