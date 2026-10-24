package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_671 {
    private int result = -1;
    private int rootValue = 0;
    public int findSecondMinimumValue(TreeNode root) {
        if (root == null) {
            return -1;
        }

        rootValue = root.val;
        findNode(root);
        return result;
    }

    private void findNode(TreeNode node) {
        if (node == null) {
            return;
        }

        if (result != -1 && node.val >= result) {
            return;
        }

        if (node.val > rootValue) {
            result = node.val;
        }

        findNode(node.left);
        findNode(node.right);
    }
}
