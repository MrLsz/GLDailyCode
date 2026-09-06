package gldailycode.dp;

import java.util.Arrays;

public class Leetcode_300 {
    public int lengthOfLIS(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        // ① dp[i]：以 nums[i] 结尾的最长递增子序列的长度
        // ② 递推公式：nums[i] > nums[j] 时，dp[i] = max(dp[i], dp[j] + 1)
        // ③ 初始化：每个元素自身构成长度 1 的子序列，全部置 1
        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1);

        int maxValue = 1;
        // ④ 遍历顺序：i 从左到右，j 检查 i 之前的所有位置
        for (int i = 1; i < nums.length; i++) {
            for (int j = i - 1; j >= 0; j--) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxValue = Math.max(maxValue, dp[i]);
        }

        // ⑤ 举例推导：nums = [0,1,0,3,2,3] -> dp = [1,2,1,3,3,4]，返回 4
        return maxValue;
    }
}
