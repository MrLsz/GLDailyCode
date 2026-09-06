package gldailycode.dp;

public class Leetcode_416 {

    public boolean canPartition(int[] nums) {
        int totalCount = 0;
        for (int num : nums) {
            totalCount += num;
        }

        if (totalCount % 2 != 0) {
            return false;
        }

        int targetCount = totalCount / 2;

        // ① dp[j]：填满容量为 j 的背包，共有多少种方式（方案数）
        int[] dp = new int[targetCount + 1];
        // ③ 初始化：dp[0] = 1（什么都不选，凑出 0 有 1 种方式），其余默认 0
        dp[0] = 1;

        // ④ 遍历顺序：先遍历物品，内层倒序（01 背包，每件只能用一次）
        for (int i = 0; i < nums.length; i++) {
            for (int j = targetCount; j >= nums[i]; j--) {
                // ② 递推公式：dp[j] += dp[j - nums[i]]
                dp[j] += dp[j - nums[i]];
            }
        }

        // ⑤ 举例推导: nums=[1,5,11,5], target=11 -> dp[11]=2（{1,5,5} 与 {11}），返回 true
        return dp[targetCount] != 0;
    }
}
