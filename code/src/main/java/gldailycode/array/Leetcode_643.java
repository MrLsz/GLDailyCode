package gldailycode.array;

public class Leetcode_643 {
// 输入：nums = [1, 12 ,-5 ,-6, 50, 3], k = 4
// 输出：12.75
// 解释：最大平均数 (12-5-6+50)/4 = 51/4 = 12.75

    public double findMaxAverage(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        long resultValue = Integer.MIN_VALUE;
        long totalSum = 0;

        int beginIndex = 0;
        for (int index = 0; index < nums.length; index++) {
            if (index - beginIndex < k) {
                totalSum += nums[index];
            } else {
                totalSum += nums[index];
                totalSum -= nums[beginIndex];
                beginIndex++;
            }

            if (index - beginIndex + 1 == k) {
                resultValue = Math.max(resultValue, totalSum);
            }
        }

        return  resultValue * 1.0 / k;
    }
}
