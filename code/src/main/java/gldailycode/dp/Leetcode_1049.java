package gldailycode.dp;

public class Leetcode_1049 {
    public int lastStoneWeightII(int[] stones) {
        if (stones == null || stones.length == 0) {
            return 0;
        }

        // ① dp[j]：容量为 j 的背包最多能装的石头重量（本题石头价值 = 重量）
        // ② 递推公式：dp[j] = max(dp[j], dp[j - stones[i]] + stones[i])
        int sum = 0;
        for (int index = 0; index < stones.length; index++) {
            sum += stones[index];
        }

        int targetNum = sum / 2;
        int[] dp = new int[targetNum + 1];

        // ③ 初始化：全 0，没有石头时背包能装的重量为 0
        // ④ 遍历顺序：外层石头正序，内层容量倒序（01 背包倒序避免重复使用同一块石头）
        for (int i = 0; i < stones.length; i++) {
            for (int j = targetNum; j >= stones[i]; j--) {
                dp[j] = Math.max(dp[j], dp[j - stones[i]] + stones[i]);
            }
        }

        // ⑤ 举例推导：两堆尽量接近 sum/2，一堆为 dp[targetNum]，另一堆为 sum - dp[targetNum]，
        //    最小差 = sum - 2 * dp[targetNum]
        return sum - dp[targetNum] - dp[targetNum];
    }
}
