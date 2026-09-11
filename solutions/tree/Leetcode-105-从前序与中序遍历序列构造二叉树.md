# Leetcode-105-从前序与中序遍历序列构造二叉树

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [从前序与中序遍历序列构造二叉树](https://leetcode.cn/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) |
| 类别 | Tree |
| 关联题目 | #106 从中序与后序遍历序列构造二叉树、#889 根据前序和后序遍历构造二叉树 |

---

## 题目描述

给定两个整数数组 `preorder` 和 `inorder`，其中 `preorder` 是二叉树的先序遍历，`inorder` 是同一棵树的中序遍历，请构造二叉树并返回其根节点。

示例：

```
输入: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
输出: [3,9,20,null,null,15,7]
```

```
输入: preorder = [-1], inorder = [-1]
输出: [-1]
```

约束：

- `1 <= preorder.length <= 3000`
- `inorder.length == preorder.length`
- `-3000 <= preorder[i], inorder[i] <= 3000`
- `preorder` 和 `inorder` 均由「不同」的值组成
- `inorder` 是树的中序遍历，`preorder` 是同一棵树的先序遍历

## 解题思路

这是一道典型的「分治 + 递归」题，核心抓住两个性质：

1. **前序遍历的第一个元素一定是当前子树的根节点**（根 - 左 - 右）；
2. **中序遍历里，根节点左边是左子树、右边是右子树**（左 - 根 - 右）。

于是可以递归地拆解：

1. 取 `preorder[preorderStart]` 作为当前子树的根；
2. 在中序数组里用哈希表定位这个根的下标 `rootIndex`；
3. 中序里 `[inorderStart, rootIndex)` 是左子树、`(rootIndex, inorderEnd)` 是右子树，由此算出左子树节点数 `leftLength = rootIndex - inorderStart`；
4. 前序里紧接着根节点的 `leftLength` 个元素就是左子树，剩下的就是右子树；
5. 分别递归构建左右子树，接到根节点上。

## 代码实现

```java
class Solution {
    private Map<Integer, Integer> inorderMap;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // 中序「值 → 下标」哈希表，用于 O(1) 定位根在中序里的位置
        inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }
        // 半开区间 [start, end)，初始覆盖整个数组
        return traversal(preorder, 0, preorder.length, inorder, 0, inorder.length);
    }

    private TreeNode traversal(int[] preorder, int preStart, int preEnd,
                               int[] inorder, int inStart, int inEnd) {
        // 区间为空（start == end）说明到达叶子节点的空子树
        if (preStart >= preEnd || inStart >= inEnd) {
            return null;
        }
        // 前序区间第一个元素就是当前子树的根
        int rootVal = preorder[preStart];
        int rootIndex = inorderMap.get(rootVal);
        // 左子树节点个数 = 根在中序的下标 - 中序区间起点
        int leftLength = rootIndex - inStart;

        TreeNode root = new TreeNode(rootVal);
        // 左子树：前序 [preStart+1, preStart+1+leftLength)，中序 [inStart, rootIndex)
        root.left = traversal(preorder, preStart + 1, preStart + 1 + leftLength,
                inorder, inStart, rootIndex);
        // 右子树：前序 [preStart+1+leftLength, preEnd)，中序 [rootIndex+1, inEnd)
        root.right = traversal(preorder, preStart + 1 + leftLength, preEnd,
                inorder, rootIndex + 1, inEnd);
        return root;
    }
}
```

复杂度：时间 O(n)（每个节点访问一次，哈希定位根是 O(1)）；空间 O(n)（哈希表存中序全部元素，递归栈深度 O(h)）。

## 关键点

1. **前序第一个元素就是根**：这是递归的切入点。前序「根 - 左 - 右」保证了任意子树的根都出现在该子树区间的最前面。
2. **中序定位根、算出左子树长度**：根在中序的下标 `rootIndex` 减去区间起点 `inStart`，就是左子树节点数 `leftLength`，它是切分前序区间的关键。
3. **区间约定必须统一**：本题统一用「半开区间 `[start, end)`」，base case 用 `>=` 判断空区间。最容易错的地方有两处——一是左子树前序区间的右边界要写成 `preStart + 1 + leftLength`（漏掉 `+1` 会让左子树少一个元素）；二是空区间必须返回 `null`，否则会越界或错位构造。
4. **哈希表 O(1) 定位根**：题目保证节点值互不相同，所以能用 `值 → 下标` 的哈希表把「找根」从 O(n) 降到 O(1)，否则每次递归都线性扫描中序会退化到 O(n²)。
5. **「不同值」是哈希表的前提**：正因为 `preorder` 和 `inorder` 均由不同值组成，才能用哈希表唯一确定根位置；若允许重复值，前序 + 中序也无法唯一构造树。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #106 | 从中序与后序遍历序列构造二叉树 | 同构题，只是根在后序的「末尾」而非前序的「开头」，其余切分逻辑一致 |
| #889 | 根据前序和后序遍历序列构造二叉树 | 少了中序，无法唯一确定左右子树边界，只能构造出「其中一种」合法结果 |
