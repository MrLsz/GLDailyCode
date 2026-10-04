package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_965 {

    public boolean isUnivalTree(TreeNode root) {
        if (root == null) {
            return false;
        }
        
        return recursion(root, root.val);
    }

    private boolean recursion(TreeNode node, int target) {
        if (node == null) {
            return true;
        }

        if (node.val != target) {
            return false;
        }

        return recursion(node.left, target) && recursion(node.right, target);
    }
}
