# LeetCode 590 — N 叉树的后序遍历

## 题目链接

<https://leetcode.cn/problems/n-ary-tree-postorder-traversal/>

## 题目描述

给定一个 N 叉树的根节点 `root`，返回其节点值的后序遍历。

N 叉树的后序遍历定义：先从左到右依次后序遍历每个子节点，最后访问根节点。

## 解题思路

后序和 #589 前序的差别只在「访问根节点的时机」。前序是「根 → 子节点」，后序是「子节点 → 根」：

1. 先递归遍历完所有子节点；
2. 最后把当前节点值加入结果。

N 叉树的 `children` 是一个 `List<Node>`，所以遍历子节点就是按 `children` 列表从左到右逐个递归，不需要区分左右。

## 代码

```java
package gldailycode.tree;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.Node;

public class Leetcode_590 {
    public List<Integer> postorder(Node root) {
        List<Integer> resultList = new ArrayList<>();
        recursion(root, resultList);
        return resultList;
    }

     private void recursion(Node node, List<Integer> resultList) {
        if (node == null) {
            return;
        }

        for (int index = 0; index < node.children.size(); index++) {
            recursion(node.children.get(index), resultList);
        }

        resultList.add(node.val);
    }
}
```

## 关键点

- 递归的「做选择」动作（`resultList.add(node.val)`）放在子节点遍历循环**之后**，这是后序的核心。
- 子节点遍历按 `children` 列表下标从左到右，天然满足「从左到右」的后序要求。
- 复杂度：O(n) 时间（每个节点访问一次）、O(n) 空间（递归栈 + 结果列表）。
