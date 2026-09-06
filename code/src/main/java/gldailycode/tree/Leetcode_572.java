package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_572 {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null || subRoot == null) {
            return false;
        }
        return traversal(root, subRoot);
    }

    private boolean traversal(TreeNode node, TreeNode targetNode) {
        if (node == null) {
            return false;
        }

        if (node.val == targetNode.val && dfs(node, targetNode)) {
            return true;
        }

        return traversal(node.left, targetNode) || traversal(node.right, targetNode);
    }

    private boolean dfs(TreeNode node, TreeNode subNode) {
        if (node == null && subNode == null) {
            return true;
        }

        if (node == null || subNode == null) {
            return false;
        }

        return node.val == subNode.val && dfs(node.left, subNode.left) && dfs(node.right, subNode.right);
    }
}
