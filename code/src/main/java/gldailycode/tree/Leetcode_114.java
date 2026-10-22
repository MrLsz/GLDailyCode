package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_114 {
    TreeNode preNode = null;
    public void flatten(TreeNode root) {
        if (root == null) {
            return;
        }

        flatten(root.right);
        flatten(root.left);

        root.right = preNode;
        root.left = null;
        preNode = root;
    }
}
