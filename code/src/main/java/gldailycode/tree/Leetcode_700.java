package gldailycode.tree;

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
