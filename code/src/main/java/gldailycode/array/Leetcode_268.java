package gldailycode.array;

public class Leetcode_268 {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        // 0 ~ n 的完整和（高斯公式）
        int expectedSum = n * (n + 1) / 2;
        // 数组实际元素和
        int actualSum = 0;
        for (int num : nums) {
            actualSum += num;
        }
        // 差值就是缺失的那个数字
        return expectedSum - actualSum;
    }
}
