package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_1448 {

   
    public int goodNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int preMax = root.val;
        return calculateGoodNodesCount(root, preMax);
    }

    public int calculateGoodNodesCount(TreeNode node, int preMaxValue) {
        if (node == null) {
            return 0;
        }

        boolean isGoodNode = preMaxValue <= node.val;
        int newPreMaxValue = Math.max(preMaxValue, node.val);

        int childCount = calculateGoodNodesCount(node.left, newPreMaxValue) + calculateGoodNodesCount(node.right, newPreMaxValue);
        if (isGoodNode) {
            return childCount + 1;
        } else {
            return childCount;
        }
    }
}
