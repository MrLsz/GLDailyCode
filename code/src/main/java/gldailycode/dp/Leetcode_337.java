package gldailycode.dp;

import gldailycode.common.TreeNode;

public class Leetcode_337 {
    public int rob(TreeNode root) {
        int[] result = recursion(root);
        return Math.max(result[0], result[1]);
    }

    public int[] recursion(TreeNode node) {
        int[] result = new int[2];
        if (node == null) {
            return result;
        }

        int[] leftResult = recursion(node.left);
        int[] rightResult = recursion(node.right);
        // 不偷当前节点
        result[0] = Math.max(leftResult[0], leftResult[1]) + Math.max(rightResult[0], rightResult[1]);

        // 偷当前节点
        result[1] = leftResult[0] + rightResult[0] + node.val;
        return result;
    }
}
