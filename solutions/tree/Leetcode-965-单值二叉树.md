# LeetCode 965 - Univalued Binary Tree（单值二叉树）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [单值二叉树](https://leetcode.cn/problems/univalued-binary-tree/) |
| 类别 | 二叉树的遍历 |
| 关联题目 | #100 相同的树 · #404 左叶子之和 · #897 递增顺序搜索树 |

---

## 题目描述

如果二叉树每个节点都具有相同的值，那么该二叉树就是单值二叉树。只有给定的树是单值二叉树时，才返回 `true`，否则返回 `false`。

示例：

```
示例 1：
输入：[1,1,1,1,1,null,1]
输出：true

示例 2：
输入：[2,2,2,5,2]
输出：false
```

约束：

- 树中节点数在 `[1, 100]` 范围内
- 每个节点的值都是 `[0, 99]` 范围内的整数

## 解题思路

判断「所有节点值都相同」，等价于「每个节点都等于根节点的值」。用递归把根值 `root.val` 作为基准 `target` 传下去，逐个比较即可。

`recursion` 的逻辑：

1. **`node == null` 返回 `true`**：空节点不参与比较，对「单值」的判断没有破坏，是递归出口；
2. **`node.val != target` 返回 `false`**：当前节点值和基准不一致，整棵树立即判定为非单值；
3. **左右子树同时满足才为 `true`**：`recursion(node.left) && recursion(node.right)`，两边都单值才是单值。

入口 `isUnivalTree` 先取 `root.val` 作 `target`，再交给 `recursion` 递归检查全树。

## 代码实现

```java
import gldailycode.common.TreeNode;

public class Leetcode_965 {

    public boolean isUnivalTree(TreeNode root) {
        if (root == null) {
            return false;
        }
        return recursion(root, root.val);
    }

    private boolean recursion(TreeNode node, int target) {
        if (node == null) {
            return true;
        }
        if (node.val != target) {
            return false;
        }
        return recursion(node.left, target) && recursion(node.right, target);
    }
}
```

复杂度：时间 O(n)（遍历每个节点一次）；空间 O(h)（递归栈深度，最坏 O(n)）。

## 关键点

1. **`target` 是根节点的值**：单值二叉树的判定基准就是 `root.val`，把它作为参数一层层传下去，每个节点只需和它比较即可。
2. **`node == null` 返回 `true`**：空节点不改变「是否单值」的结论，是递归正确终止的关键；返回 `false` 反而会让任何叶子节点下的空指针把结果误判成非单值。
3. **用 `&&` 连接左右结果**：只要左子树或右子树任一出现不一致（返回 `false`），整体就是 `false`；`&&` 的短路特性也能在发现不一致时提前停止。
4. **发现不一致立即返回，不再下探**：`node.val != target` 直接 `return false`，避免无谓地继续遍历剩余节点。
