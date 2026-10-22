# Leetcode-872-叶子相似的树

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [叶子相似的树](https://leetcode.cn/problems/leaf-similar-trees/) |
| 类别 | Tree |
| 关联题目 | #94 二叉树的中序遍历、#100 相同的树、#404 左叶子之和 |

---

## 题目描述

请考虑一棵二叉树上所有的叶子，这些叶子的值按从左到右的顺序排列形成一个**叶值序列**。

如果有两棵二叉树的叶值序列是相同的，那么我们就认为它们是**叶相似**的。

如果给定的两个根结点分别为 `root1` 和 `root2` 的树是叶相似的，则返回 `true`；否则返回 `false`。

示例：

```
输入：root1 = [3,5,1,6,2,9,8,null,null,7,4], root2 = [3,5,1,6,7,4,2,null,null,null,null,null,null,9,8]
输出：true
解释：两棵树的叶值序列都是 [6, 7, 4, 9, 8]
```

```
输入：root1 = [1,2,3], root2 = [1,3,2]
输出：false
```

约束：

- 给定的两棵树结点数在 `[1, 200]` 范围内
- 给定的两棵树上的值在 `[0, 200]` 范围内

## 解题思路

题意其实已经把算法写出来了：只要把两棵树的「叶值序列」都收集出来，比较两个序列是否相等即可。所以整道题拆成两步：

1. **收集叶子**：遍历整棵树，把所有叶子节点的值按从左到右的顺序塞进一个 `List`；
2. **比较序列**：两个 `List` 用 `equals` 直接比较。

第 1 步是核心。要保证「从左到右」，用普通的先序遍历（根 - 左 - 右）就够了——先序天然先访问左子树、再访问右子树，遇到叶子时它的顺序就自动是左到右。`convertTree` 函数做三件事：

- 空节点直接返回；
- 左右孩子都为空（叶子），把值加进列表并返回；
- 否则先递归左子树、再递归右子树。

对两棵树分别调用一次，得到 `node1List` 和 `node2List`，最后 `node1List.equals(node2List)` 就是答案。`List.equals` 会逐个元素比较（元素相同且顺序相同才相等），正好满足「叶值序列相同」的定义。

复杂度：时间 O(n1 + n2)（遍历两棵树所有节点）；空间 O(n1 + n2)（两个叶值列表加递归栈，最坏叶节点数 O(n)）。

## 代码实现

```java
package gldailycode.tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_872 {
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> node1List = new ArrayList<>();
        List<Integer> node2List = new ArrayList<>();

        convertTree(root1, node1List);
        convertTree(root2, node2List);
        return node1List.equals(node2List);
    }

    private void convertTree(TreeNode node, List<Integer> pathList) {
        if (node == null) {
            return;
        }

        if (node.left == null && node.right == null) {
            pathList.add(node.val);
            return;
        }

        convertTree(node.left, pathList);
        convertTree(node.right, pathList);
    }
}
```

## 关键点

1. **`List.equals` 一步完成序列比较**：它同时校验元素值和顺序，正好对应「叶值序列相同」的定义，省去手写循环比较。
2. **先序遍历天然保证「从左到右」**：先左后右的访问顺序，使得叶子的收集顺序自动等于从左到右的叶值序列，无需额外排序或标记。
3. **叶子判断是 `left == null && right == null`**：这是叶子的精确定义，只有同时没有左右孩子的节点才算叶子，单侧为空不是叶子。
4. **空节点不收集、直接返回**：既终止递归，也不会把 `null` 误加进序列。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #94 | 二叉树的中序遍历 | 同为「遍历收集节点值到列表」的套路，只是收集对象不同 |
| #100 | 相同的树 | 本题是比较「叶值序列」，它比较的是「完整结构和值」 |
| #404 | 左叶子之和 | 同为处理叶子节点，但只挑左叶子并求和，不收集完整序列 |
