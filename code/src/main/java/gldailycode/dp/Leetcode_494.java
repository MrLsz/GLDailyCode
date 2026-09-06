package gldailycode.dp;

public class Leetcode_494 {
    public int findTargetSumWays(int[] nums, int target) {
        // 数学变换：取正号的集合之和 left = (target + sum) / 2
        int sum = 0;
        for (int index = 0; index < nums.length; index++) {
            sum += nums[index];
        }

        // 无解判断：凑不出（|target| > sum）或 left 不是整数（target+sum 为奇数）
        if (Math.abs(target) > sum || (target + sum) % 2 != 0) {
            return 0;
        }

        // 转化为背包问题：从 nums 中选若干个数，凑出容量 targetNum 的组合数
        int targetNum = (target + sum) / 2;

        // ① dp[j]：凑出容量 j 的组合数（方案数）
        // ② 递推公式：dp[j] += dp[j - nums[i]]（计数型，不是 max 最值型）
        // ③ 初始化：dp[0] = 1（什么都不选是凑出 0 的唯一方案）
        int[] dp = new int[targetNum + 1];
        dp[0] = 1;

        // ④ 遍历顺序：01 背包——物品在外，容量 j 倒序（每个数只能选一次）
        for (int i = 0; i < nums.length; i++) {
            for (int j = targetNum; j >= nums[i]; j--) {
                dp[j] += dp[j - nums[i]];
            }
        }

        // ⑤ 举例推导：nums = [1,1,1,1,1], target = 3 -> targetNum = 4 -> dp[4] = 5
        return dp[targetNum];
    }
}
