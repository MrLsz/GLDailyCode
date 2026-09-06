package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_543 {
    private int maxValue = Integer.MIN_VALUE;
    public int diameterOfBinaryTree(TreeNode root) {
        traversal(root);
        return maxValue;
    }

    public int traversal(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftDepth = traversal(node.left);
        int rightDepth = traversal(node.right);
        maxValue = Math.max(maxValue, leftDepth + rightDepth);
        return Math.max(leftDepth, rightDepth) + 1;
    }
}
