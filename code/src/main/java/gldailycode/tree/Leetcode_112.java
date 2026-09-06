package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_112 {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return traversal(root, 0, targetSum);
    }

    public boolean traversal(TreeNode node, int currentValue, int targetSum) {
        if (node == null) {
            return false;
        }

        int newCurrentValue = node.val + currentValue;
        if (node.left == null && node.right == null) {
            return newCurrentValue == targetSum;
        }

        return traversal(node.left, newCurrentValue, targetSum) || traversal(node.right, newCurrentValue, targetSum);
    }
}
