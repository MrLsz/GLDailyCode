package gldailycode.array;

public class Leetcode_977 {
    public int[] sortedSquares(int[] nums) {
        if (nums == null || nums.length == 0) {
            return nums;
        }

        // 平方后最大值只可能出现在原数组两端，结果数组从后往前填
        int[] resultNums = new int[nums.length];
        int resultNumsIndex = nums.length - 1;

        int beginIndex = 0;
        int endIndex = nums.length - 1;
        while (beginIndex <= endIndex) {
            int beginNum = nums[beginIndex] * nums[beginIndex];
            int endNum = nums[endIndex] * nums[endIndex];
            // 两端平方大的那个放到结果末尾，对应指针向内收缩
            if (beginNum > endNum) {
                beginIndex++;
                resultNums[resultNumsIndex--] = beginNum;
            } else {
                endIndex--;
                resultNums[resultNumsIndex--] = endNum;
            }
        }

        return resultNums;
    }
}
