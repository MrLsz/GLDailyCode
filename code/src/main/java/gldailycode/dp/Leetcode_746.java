package gldailycode.dp;

public class Leetcode_746 {
    public int minCostClimbingStairs(int[] cost) {
        if (cost == null || cost.length == 0) {
            return 0;
        }

        // dp[i]：支付 cost[i] 踏上第 i 阶时，累计的最小花费
        int[] dp = new int[cost.length];
        // 初始化：起点可选第 0 或第 1 阶，直接支付对应 cost
        dp[0] = cost[0];
        dp[1] = cost[1];
        // 递推：第 i 阶只能从 i-1 或 i-2 跨上来，取较小者再付 cost[i]
        for (int i = 2; i < cost.length; i++) {
            dp[i] = Math.min(dp[i - 1], dp[i - 2]) + cost[i];
        }
        // 楼顶在 n 之外：从 n-1 或 n-2 任意跨 1/2 步即到顶，取较小者
        return Math.min(dp[cost.length - 1], dp[cost.length - 2]);
    }
}
