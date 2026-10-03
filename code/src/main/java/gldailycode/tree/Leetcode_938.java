package gldailycode.tree;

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
