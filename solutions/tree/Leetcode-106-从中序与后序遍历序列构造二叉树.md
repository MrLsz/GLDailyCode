# LeetCode 106 - Construct Binary Tree from Inorder and Postorder Traversal（从中序与后序遍历序列构造二叉树）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [从中序与后序遍历序列构造二叉树](https://leetcode.cn/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) |
| 类别 | 二叉树的构造 |
| 关联题目 | #105 从前序与中序遍历序列构造二叉树 · #889 根据前序和后序构造二叉树 |

---

## 题目描述

给定两个整数数组 `inorder` 和 `postorder`，其中 `inorder` 是二叉树的中序遍历，`postorder` 是同一棵树的后序遍历，请构造并返回这棵二叉树。

示例：

```
输入：inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]
输出：[3,9,20,null,null,15,7]
```

约束：

- `1 <= inorder.length <= 3000`
- 数组中的值互不相同
- 两个数组都保证能唯一确定一棵二叉树

## 解题思路

「中序 + 后序」构造二叉树的经典递归，核心是**用后序的最后一个元素定位根，再用中序切分左右子树**。

1. **后序的最后一个元素是根**：后序遍历「左右根」，所以 `postorder[postorderEnd]` 一定是当前子树的根，记为 `midNumber`；
2. **中序里找根的位置**：`inorderMap` 是「值 → 下标」的哈希表，`inorderIndex = inorderMap.get(midNumber)` 一步拿到根在中序里的下标。中序是「左根右」，所以 `[inorderStart, inorderIndex-1]` 是左子树、`[inorderIndex+1, inorderEnd]` 是右子树；
3. **左子树大小 `leftSize = inorderIndex - inorderStart`**：这是切分后序数组的关键——后序是「左右根」，去掉末尾的根后，前面 `leftSize` 个元素属于左子树，剩下的是右子树；
4. **递归左右子树**：
   - 左子树：中序 `[inorderStart, inorderIndex-1]`，后序 `[postorderStart, postorderStart+leftSize-1]`；
   - 右子树：中序 `[inorderIndex+1, inorderEnd]`，后序 `[postorderStart+leftSize, postorderEnd-1]`（末尾的根已经被用掉，所以右子树的末位是 `postorderEnd-1`）。

递归出口 `inorderStart > inorderEnd || postorderStart > postorderEnd`：区间为空说明没有节点了，返回 `null`。

## 代码实现

```java
import java.util.HashMap;
import java.util.Map;

import gldailycode.common.TreeNode;

public class Leetcode_106 {

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        Map<Integer, Integer> inorderMap = new HashMap<>();
        for (int index = 0; index < inorder.length; index++) {
            inorderMap.put(inorder[index], index);
        }

        return recursion(
            inorder, 0,
            inorder.length - 1,
            postorder,
            0,
            postorder.length - 1,
            inorderMap
        );
    }

    public TreeNode recursion(
        int[] inorder,
        int inorderStart,
        int inorderEnd,
        int[] postorder,
        int postorderStart,
        int postorderEnd,
        Map<Integer, Integer> inorderMap
    ) {
        if (inorderStart > inorderEnd || postorderStart > postorderEnd) {
            return null;
        }

        int midNumber = postorder[postorderEnd];
        int inorderIndex = inorderMap.getOrDefault(midNumber, -1);
        if (inorderIndex == -1) {
            return null;
        }

        int leftSize = inorderIndex - inorderStart;
        TreeNode node = new TreeNode(midNumber);
        node.left = recursion(inorder, inorderStart, inorderIndex - 1, postorder, postorderStart, postorderStart + leftSize - 1, inorderMap);
        node.right = recursion(inorder, inorderIndex + 1, inorderEnd, postorder, postorderStart + leftSize, postorderEnd - 1, inorderMap);
        return node;
    }
}
```

复杂度：时间 O(n)（哈希表把「找根在中序里的位置」从 O(n) 降到 O(1)，共 n 个节点）；空间 O(n)（`inorderMap` 存 n 个键值对 + 递归栈 O(h)）。

## 关键点

1. **后序末尾是根，中序定位切分点**：这是整道题的两个支点——根由后序给出，左右子树边界由中序给出，二者配合才能唯一确定树结构。
2. **`leftSize` 是切分后序的关键**：后序「左右根」去掉末尾根后，前 `leftSize` 个元素必然是左子树的后序、剩下的是右子树的后序。算错 `leftSize` 会导致左右子树的后序区间错位。
3. **`inorderMap` 把找根降到 O(1)**：不预处理的话，每层递归都要在中序里线性搜根的位置，总复杂度会退化成 O(n²)；哈希表预处理后整体 O(n)。
4. **递归出口同时判两个区间**：中序和后序只要有一个区间为空（`start > end`）就返回 `null`，二者长度始终一致，判任一即可、判两个更保险。
