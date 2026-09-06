package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_111 {

    private int minDepth = Integer.MAX_VALUE;

    public int minDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        traversal(root, 1);
        return minDepth;
    }

    private void traversal(TreeNode node, int depth) {
        // 叶子节点：刷新最小深度
        if (node.left == null && node.right == null) {
            minDepth = Math.min(minDepth, depth);
            return;
        }
        if (node.left != null) {
            traversal(node.left, depth + 1);
        }
        if (node.right != null) {
            traversal(node.right, depth + 1);
        }
    }
}
