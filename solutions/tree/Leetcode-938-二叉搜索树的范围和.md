# LeetCode 938 - Range Sum of BST（二叉搜索树的范围和）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [二叉搜索树的范围和](https://leetcode.cn/problems/range-sum-of-bst/) |
| 类别 | 二叉搜索树（BST） |
| 关联题目 | #700 二叉搜索树中的搜索 · #98 验证二叉搜索树 · #530 二叉搜索树的最小绝对差 |

---

## 题目描述

给定二叉搜索树（BST）的根节点 `root` 和两个整数 `low`、`high`，返回所有节点值在 `[low, high]` 范围内（含边界）的节点值之和。

示例：

```
示例 1：
输入：root = [10,5,15,3,7,null,18], low = 7, high = 15
输出：32
解释：范围内的节点是 7、10、15，和 = 32

示例 2：
输入：root = [10,5,15,3,7,13,18,1,null,6], low = 6, high = 10
输出：23
```

约束：

- 节点数在 `[1, 2*10^4]` 范围内
- `1 <= Node.val <= 10^5`
- `1 <= low <= high <= 10^5`
- 所有节点值互不相同
- `root` 是二叉搜索树

## 解题思路

最朴素的思路是「遍历整棵树，把落在范围内的值加起来」，但那样没用到 BST 的性质，会白白扫很多无关节点。BST 的中序有序性让我们可以**剪枝**：

1. **`node.val > high`**：当前节点都超出上界了，那它的右子树（值只会更大）必然全部超界，**只递归左子树**即可；
2. **`node.val < low`**：当前节点低于下界，那它的左子树（值只会更小）必然全部低于下界，**只递归右子树**即可；
3. **`low <= node.val <= high`**：当前节点在范围内，累加 `node.val`，同时左右子树都可能还有范围内的节点，两边都递归。

通过「大于上界砍右、小于下界砍左」，把整棵树的遍历收缩成「只扫可能落在范围内的那部分」，平均复杂度从 O(n) 降到接近 O(h)。

## 代码实现

```java
import gldailycode.common.TreeNode;

public class Leetcode_938 {
    public int rangeSumBST(TreeNode root, int low, int high) {
        return recursion(root, low, high);
    }

    private int recursion(TreeNode node, int low, int high) {
        if (node == null) {
            return 0;
        }

        if (node.val > high) {
            return recursion(node.left, low, high);
        }

        if (node.val < low) {
            return recursion(node.right, low, high);
        }

        return node.val + recursion(node.left, low, high) + recursion(node.right, low, high);
    }
}
```

复杂度：时间 O(n)（最坏情况下范围内覆盖全树，需全遍历；但平均利用剪枝只需扫部分节点）；空间 O(h)（递归栈深度）。

## 关键点

1. **两个剪枝条件的方向不能反**：`node.val > high` 砍掉右子树（右边更大更超界）、`node.val < low` 砍掉左子树（左边更小更低于下界），方向反了会把该累加的节点剪掉。
2. **范围内才累加 `node.val`**：只有 `low <= node.val <= high` 时才加当前节点值，同时左右子树都要递归（因为两边都可能还有范围内的节点）。
3. **剪枝的两个 `if` 和最后的 `return` 是互斥分支**：命中「大于上界」或「小于下界」就直接返回单边递归结果，不会再走到最后的累加 `return`，逻辑清晰。
4. **`node == null` 返回 0**：空节点对和没有贡献，这是递归的出口。
