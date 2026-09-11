package gldailycode.tree;

import java.util.HashMap;
import java.util.Map;

import gldailycode.common.TreeNode;

public class Leetcode_105 {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // 中序「值 → 下标」哈希表，用于 O(1) 定位根在中序里的位置
        Map<Integer, Integer> inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }
        // 半开区间 [start, end)，初始覆盖整个数组
        return traversal(preorder, 0, preorder.length, inorder, 0, inorder.length, inorderMap);
    }

    private TreeNode traversal(int[] preorder, int preorderStart, int preorderEnd,
                               int[] inorder, int inorderStart, int inorderEnd,
                               Map<Integer, Integer> inorderMap) {
        // 区间为空（start == end）说明到达叶子节点的空子树
        if (preorderStart >= preorderEnd || inorderStart >= inorderEnd) {
            return null;
        }
        // 前序区间第一个元素就是当前子树的根
        int rootVal = preorder[preorderStart];
        int rootIndex = inorderMap.get(rootVal);
        // 左子树节点个数 = 根在中序的下标 - 中序区间起点
        int leftLength = rootIndex - inorderStart;

        TreeNode root = new TreeNode(rootVal);
        // 左子树：前序 [preorderStart+1, preorderStart+1+leftLength)，中序 [inorderStart, rootIndex)
        root.left = traversal(preorder, preorderStart + 1, preorderStart + 1 + leftLength,
                inorder, inorderStart, rootIndex, inorderMap);
        // 右子树：前序 [preorderStart+1+leftLength, preorderEnd)，中序 [rootIndex+1, inorderEnd)
        root.right = traversal(preorder, preorderStart + 1 + leftLength, preorderEnd,
                inorder, rootIndex + 1, inorderEnd, inorderMap);
        return root;
    }
}
