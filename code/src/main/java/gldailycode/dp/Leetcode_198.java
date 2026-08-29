package gldailycode.dp;

public class Leetcode_198 {

    public int rob(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        if (nums.length == 1) {
            return nums[0];
        }

        // ① dp[i]：考虑下标 0 ~ i 的房屋（含 i），能偷到的最大金额
        int[] dp = new int[nums.length];

        // ② 递推公式：dp[i] = max(dp[i - 1], dp[i - 2] + nums[i])
        //    偷 i   -> 第 i-1 间不能偷，只能由 dp[i - 2] 转移，得 dp[i - 2] + nums[i]
        //    不偷 i -> 最大金额就是前 i-1 间的最优解，得 dp[i - 1]
        // ③ 初始化：dp[0] 只能偷第 0 间；dp[1] 在两间中取大的
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        // ④ 遍历顺序：从小到大，dp[i] 依赖 dp[i - 1] 和 dp[i - 2]
        for (int index = 2; index < nums.length; index++) {
            dp[index] = Math.max(dp[index - 1], dp[index - 2] + nums[index]);
        }

        // ⑤ 举例推导：nums = [2,7,9,3,1] -> dp = [2,7,11,11,12]
        return dp[nums.length - 1];
    }
}
