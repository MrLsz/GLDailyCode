package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_108 {
    public TreeNode sortedArrayToBST(int[] nums) {
        if (nums == null || nums.length == 0) {
            return null;
        }
        
        return recursion(nums, 0, nums.length - 1);
    }

    private TreeNode recursion(int[] nums, int leftIndex, int rightIndex) {
        if (leftIndex > rightIndex) {
            return null;
        }

        int midIndex = leftIndex + (rightIndex - leftIndex) / 2;
        TreeNode treeNode = new TreeNode(nums[midIndex]);
        treeNode.left = recursion(nums, leftIndex, midIndex - 1);
        treeNode.right = recursion(nums, midIndex + 1, rightIndex);
        return treeNode;
    }
}
