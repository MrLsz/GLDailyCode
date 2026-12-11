package hot200;

import gldailycode.common.TreeNode;

public class hot_112 {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return recursion(root, 0, targetSum);
    }


    public boolean recursion(TreeNode node, int currentSum, int targetSum) {
        if (node == null) {
            return false;
        }

        int newCurrentSum = currentSum + node.val;
        if (node.left == null && node.right == null) {
            return newCurrentSum == targetSum;
        }

        return recursion(node.left, newCurrentSum, targetSum) || recursion(node.right, newCurrentSum, targetSum);
    }
}
