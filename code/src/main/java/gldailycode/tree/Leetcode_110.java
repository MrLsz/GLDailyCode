package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_110 {
    public boolean isBalanced(TreeNode root) {
        return traversal(root) != -1;
    }

    private int traversal(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftDepth = traversal(node.left);
        int rightDepth = traversal(node.right);

        if (leftDepth == -1 || rightDepth == -1) {
            return -1;
        }

        if (Math.abs(leftDepth - rightDepth) <= 1) {
            return Math.max(leftDepth, rightDepth) + 1;
        } else {
            return -1;
        }
    }
}
