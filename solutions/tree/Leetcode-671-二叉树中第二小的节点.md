# LeetCode 671 — 二叉树中第二小的节点

## 题目链接

<https://leetcode.cn/problems/second-minimum-node-in-a-binary-tree/>

## 题目描述

给定一个特殊的二叉树：每个节点要么没有子节点，要么有两个子节点，并且每个节点的值等于其两个子节点值中较小的那个，即 `root.val = min(root.left.val, root.right.val)`。

找出这棵树中**第二小**的值（严格大于根节点值的最小值）；如果不存在，返回 `-1`。

## 解题思路

这棵树有一个关键性质：从根往下，任何一条路径上的节点值**单调不减**。因为根的值是左右子树的最小值，所以根一定不大于它的任何后代。

于是「第二小」就等价于：**所有严格大于根值的节点值里的最小值**。可以用一次 DFS 遍历整棵树，维护一个 `result`：

1. `rootValue` 记录根的值；
2. 遍历时遇到 `node.val > rootValue` 的节点，它就是「比根大」的候选，尝试更新 `result`；
3. 剪枝：一旦 `result` 已经确定，遇到 `node.val >= result` 的节点直接返回——因为它的整棵子树值只会更大，不可能比当前 `result` 更小，没必要继续往下看。

由于剪枝保证 `result` 只会被更小的候选覆盖，遍历结束后 `result` 就是「严格大于根值的最小值」，即第二小；若始终没找到大于根值的节点，`result` 保持初始的 `-1`，正好符合「不存在返回 -1」的要求。

## 代码

```java
package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_671 {
    private int result = -1;
    private int rootValue = 0;
    public int findSecondMinimumValue(TreeNode root) {
        if (root == null) {
            return -1;
        }

        rootValue = root.val;
        findNode(root);
        return result;
    }

    private void findNode(TreeNode node) {
        if (node == null) {
            return;
        }

        if (result != -1 && node.val >= result) {
            return;
        }

        if (node.val > rootValue) {
            result = node.val;
        }

        findNode(node.left);
        findNode(node.right);
    }
}
```

## 关键点

- 依赖这棵特殊树的「根 = 子节点最小值」性质，节点值从根往下单调不减，所以「第二小」就是「比根大的最小节点值」。
- 剪枝 `node.val >= result` 能安全跳过整棵子树，是因为子树值只会更大，不可能再刷新更小的 `result`。
- `result` 初始 `-1` 兼作「未找到」的哨兵：没找到任何大于根值的节点时自然返回 `-1`，与题目要求一致。
- 复杂度：O(n) 时间（最坏遍历所有节点）、O(h) 空间（递归栈）。
