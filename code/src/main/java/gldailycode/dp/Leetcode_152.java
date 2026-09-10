package gldailycode.dp;

public class Leetcode_152 {
    public int maxProduct(int[] nums) {
        // ① dp[i][0]：以 nums[i] 结尾的乘积最大子数组；dp[i][1]：以 nums[i] 结尾的乘积最小子数组
        // ② 递推公式：候选 = {nums[i] 单独成段, maxDp[i-1]*nums[i], minDp[i-1]*nums[i]}
        //    maxDp[i] = max(候选)，minDp[i] = min(候选)（负数乘最小反而最大）
        int result = Integer.MIN_VALUE; // 记录全局最大，答案不一定以最后一个元素结尾
        int[][] dp = new int[nums.length][2];

        // ③ 初始化：第一个元素的最大/最小乘积都是它自己
        dp[0][0] = nums[0];
        dp[0][1] = nums[0];
        result = dp[0][0];

        // ④ 遍历顺序：i 从 1 正序，dp[i] 只依赖 dp[i-1]
        for (int i = 1; i < nums.length; i++) {
            int temp0 = dp[i - 1][0] * nums[i]; // 延续最大乘积
            int temp1 = dp[i - 1][1] * nums[i]; // 延续最小乘积
            dp[i][0] = Math.max(nums[i], Math.max(temp0, temp1));
            dp[i][1] = Math.min(nums[i], Math.min(temp0, temp1));
            result = Math.max(result, dp[i][0]);
        }

        // ⑤ 举例推导：nums=[2,3,-2,4] -> result=6（2*3，不以末尾结尾）
        return result;
    }
}
