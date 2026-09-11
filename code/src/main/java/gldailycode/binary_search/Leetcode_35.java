package gldailycode.binary_search;

public class Leetcode_35 {
    public int searchInsert(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int leftIndex = 0;
        int rightIndex = nums.length - 1;
        while (leftIndex <= rightIndex) {
            // 防溢出写法：等价于 (leftIndex + rightIndex) / 2，但 leftIndex + rightIndex 不会溢出
            int midIndex = leftIndex + (rightIndex - leftIndex) / 2;
            if (nums[midIndex] == target) {
                return midIndex;
            } else if (nums[midIndex] < target) {
                leftIndex = midIndex + 1;
            } else {
                rightIndex = midIndex - 1;
            }
        }

        // 循环退出时 leftIndex > rightIndex，leftIndex 正好落在 target 应插入的位置
        return leftIndex;
    }
}
