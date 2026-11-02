package gldailycode.binary_search;

public class Leetcode_34 {
    public int[] searchRange(int[] nums, int target) {
        return new int[]{
            findTargetIndex(nums, target, true), 
            findTargetIndex(nums, target, false)
        };
    }


    public int findTargetIndex(int[] nums, int target, boolean findLeftIndex) {
        int leftIndex = 0;
        int rightIndex = nums.length - 1;
        int targetIndex = -1;

        while(leftIndex <= rightIndex) {
            int midIndex = leftIndex + (rightIndex - leftIndex) / 2;
            if (nums[midIndex] == target) {
                targetIndex = midIndex;

                if (findLeftIndex) {
                    rightIndex = midIndex - 1;
                } else {
                    leftIndex = midIndex + 1;
                }
                
            } else if (nums[midIndex] > target) {
                rightIndex = midIndex - 1;
            } else {
                leftIndex = midIndex + 1;
            }
        }

        return targetIndex;
    }
}
