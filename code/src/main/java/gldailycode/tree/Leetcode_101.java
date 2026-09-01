package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_101 {
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }

        return traversal(root.left, root.right);
    }

    public boolean traversal(TreeNode leftNode, TreeNode rightNode) {
        if (leftNode == null && rightNode == null) {
            return true;
        }

        if (leftNode != null && rightNode != null) {
            return leftNode.val == rightNode.val &&
                traversal(leftNode.left, rightNode.right) &&
                traversal(leftNode.right, rightNode.left);
        }

        return false;
    }
}
