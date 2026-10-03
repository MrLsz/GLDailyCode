package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_404 {
    public int sumOfLeftLeaves(TreeNode root) {
        return recursion(root, false);
    }

    private int recursion(TreeNode node, boolean isLeftNode) {
        if (node == null) {
            return 0;
        }

        if (node.left == null && node.right == null) {
            if (isLeftNode) {
                return node.val;
            } else {
                return 0;
            }
        }

        return recursion(node.left, true) + recursion(node.right, false);
    }
}
