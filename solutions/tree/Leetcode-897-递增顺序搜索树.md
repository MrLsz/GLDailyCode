# LeetCode 897 - Increasing Order Search Tree（递增顺序搜索树）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [递增顺序搜索树](https://leetcode.cn/problems/increasing-order-search-tree/) |
| 类别 | 二叉搜索树（BST） |
| 关联题目 | #530 二叉搜索树的最小绝对差 · #501 二叉搜索树中的众数 · #94 二叉树的中序遍历 |

---

## 题目描述

给你一棵二叉搜索树，请按中序遍历重新排列树，使树中最左边的节点现在是树的根，并且每个节点没有左子节点，只有一个右子节点。

示例：

```
输入：root = [5,3,6,2,4,null,8,1,null,null,null,7,9]
输出：[1,null,2,null,3,null,4,null,5,null,6,null,7,null,8,null,9]
```

约束：

- 树中节点数在 `[1, 100]` 范围内
- `0 <= Node.val <= 1000`

## 解题思路

BST 的中序遍历天然是**升序序列**，而题目要的「递增顺序搜索树」其实就是把这个升序序列**全部串在右指针上**，形成一条只有右子节点的链。

做法分两步：

1. **`dfs` 中序收集**：`dfs(node.left)` → 记录 `node.val` → `dfs(node.right)`，把整棵树按升序填进 `numberList`（左根右的经典中序）。
2. **`buildTree` 右斜建树**：从 `index` 位置取数建节点，`node.right = buildTree(index + 1)` 递归挂右子树，左子树始终保持为 `null`，直到 `index` 越界返回 `null`。

因为 `numberList` 已经有序，`buildTree` 只是把有序数组「串成一条只往右走的链」，所以最终结果满足「每个节点没有左子节点、只有一个右子节点、且整体递增」。

## 代码实现

```java
import java.util.ArrayList;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_897 {
    public TreeNode increasingBST(TreeNode root) {
        List<Integer> numberList = new ArrayList<>();
        dfs(root, numberList);
        return buildTree(numberList, 0);
    }

    private void dfs(TreeNode node, List<Integer> numberList) {
        if (node == null) {
            return;
        }
        dfs(node.left, numberList);
        numberList.add(node.val);
        dfs(node.right, numberList);
    }

    private TreeNode buildTree(List<Integer> numberList, Integer index) {
        if (index >= numberList.size()) {
            return null;
        }
        TreeNode node = new TreeNode(numberList.get(index));
        node.right = buildTree(numberList, index + 1);
        return node;
    }
}
```

复杂度：时间 O(n)（中序遍历 + 建树各扫一遍）；空间 O(n)（`numberList` 存全部 n 个值 + 递归栈 O(h)）。

## 关键点

1. **中序 = 升序是 BST 的核心性质**：`dfs` 的左根右顺序保证了 `numberList` 严格递增，这是后续「递增顺序」的前提。
2. **`buildTree` 只挂右指针**：`node.right = buildTree(index + 1)`，左指针不赋值（默认为 `null`），从而满足「每个节点没有左子节点」。
3. **`index >= numberList.size()` 是建树出口**：和遍历数组一样，越界即返回 `null`，自然终结右链。
4. **「最左节点变成根」**：中序第一个元素是最小值（最左节点），`buildTree(numberList, 0)` 从下标 0 开始，所以最小值成为新根。
