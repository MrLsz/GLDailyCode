package gldailycode.dp;

public class Leetcode_377 {
    public int combinationSum4(int[] nums, int target) {
        // dp[j] 表示凑出总和 j 的排列个数（顺序不同的序列算不同排列）
        // 递推：dp[j] += dp[j - nums[i]]（枚举排列的最后一个数）
        int[] dp = new int[target + 1];

        // 初始化：凑出 0 有 1 种方式（空排列），也是递推起点
        dp[0] = 1;

        // 遍历顺序：外层背包、内层物品 → 排列数（#518 组合数才是外层物品）
        for (int j = 0; j <= target; j++) {
            for (int i = 0; i < nums.length; i++) {
                if (j >= nums[i]) {
                    dp[j] = dp[j] + dp[j - nums[i]];
                }
            }
        }

        return dp[target];
    }
}
