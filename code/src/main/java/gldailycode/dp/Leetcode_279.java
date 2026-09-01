package gldailycode.dp;

import java.util.Arrays;

public class Leetcode_279 {
    public int numSquares(int n) {
        int[] dp = new int[n + 1];

        // dp[i] 和为i的完全平方数的最少数量
        // dp[i] = min(dp[i - j * j] + 1, dp[i])

        // 初始化数组
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        // 遍历
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j * j <= i; j++) {
                dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
            }
        }

        return dp[n];
    }
}
