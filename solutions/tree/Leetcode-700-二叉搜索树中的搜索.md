# LeetCode 700 - Search in a Binary Search Tree（二叉搜索树中的搜索）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [二叉搜索树中的搜索](https://leetcode.cn/problems/search-in-a-binary-search-tree/) |
| 类别 | 二叉搜索树（BST） |
| 关联题目 | #98 验证二叉搜索树 · #235 二叉搜索树的最近公共祖先 · #938 二叉搜索树的范围和 |

---

## 题目描述

给定二叉搜索树（BST）的根节点 `root` 和一个整数 `val`，在 BST 中找到节点值等于 `val` 的节点并返回以该节点为根的子树。如果节点不存在，返回 `null`。

示例：

```
示例 1：
输入：root = [4,2,7,1,3], val = 2
输出：[2,1,3]

示例 2：
输入：root = [4,2,7,1,3], val = 5
输出：[]
```

约束：

- 节点数在 `[1, 5000]` 范围内
- `1 <= Node.val <= 10^7`
- `root` 是二叉搜索树
- `1 <= val <= 10^7`

## 解题思路

BST 有一条核心性质：**任意节点的左子树所有值都小于它，右子树所有值都大于它**。所以搜索时不需要像普通二叉树那样左右都找，而是每一层都能「砍掉一半」：

1. **`node == null` 直接返回 null**：走到空节点说明这个值不在树里；
2. **`node.val == value` 命中**：返回当前节点（它就是所求子树的根）；
3. **`node.val > value`**：目标值更小，只可能在左子树，递归搜左子树；
4. **否则（`node.val < value`）**：目标值更大，只可能在右子树，递归搜右子树。

因为每层只往一个方向走，这条路径就是从根到目标节点（或到空节点）的一条链，天然是 O(h) 的效率。

## 代码实现

```java
import gldailycode.common.TreeNode;

public class Leetcode_700 {
    public TreeNode searchBST(TreeNode root, int val) {
        return recursion(root, val);
    }

    private TreeNode recursion(TreeNode node, int value) {
        if (node == null) {
            return null;
        }

        if (node.val == value) {
            return node;
        }

        if (node.val > value) {
            return recursion(node.left, value);
        } else {
            return recursion(node.right, value);
        }
    }
}
```

复杂度：时间 O(h)（h 为树高，平均 O(log n)，最坏退化成链 O(n)）；空间 O(h)（递归栈深度）。

## 关键点

1. **利用 BST 性质「只搜一边」**：`node.val > value` 就只搜左子树、否则只搜右子树，这是 BST 搜索比普通二叉树快的关键，不需要左右都递归。
2. **命中即返回节点本身**：题目要求返回「以该节点为根的子树」，所以直接返回 `node`，不是返回 `node.val`。
3. **`node == null` 是递归出口**：既能处理「值不存在」的返回 null，也是递归停止的边界。
4. **比较方向不能写反**：`node.val > value` 说明 `value` 小、在左边；写成 `node.val > value` 时搜右子树就反了。
