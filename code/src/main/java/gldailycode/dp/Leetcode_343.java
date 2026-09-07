package gldailycode.dp;

public class Leetcode_343 {
    public int integerBreak(int n) {
        if (n <= 1) {
            return 0;
        }

        // ① dp[i]：将 i 拆分成至少两个正整数之和后的最大乘积
        // ② 递推公式：dp[i] = max((i - j) * j, dp[i - j] * j)  —— j 拆出来后，
        //    剩余 (i-j) 可选择「不再拆」（直接乘）或「继续拆」（取 dp[i-j]）
        // ③ 初始化：dp[2] = 1（2 只能拆成 1+1）；dp[0]、dp[1] 无意义不使用
        // ④ 遍历顺序：i 从 3 到 n 正序，内层 j 从 1 遍历到 i-1（依赖更小的 dp 已算出）
        int[] dp = new int[n + 1];
        dp[2] = 1;

        for (int i = 3; i <= n; i++) {
            for (int j = 1; j < i; j++) {
                dp[i] = Math.max((i - j) * j, Math.max(dp[i], dp[i - j] * j));
            }
        }

        // ⑤ 举例推导：n=10 -> dp = [0,0,1,2,4,6,9,12,18,27,36]，返回 dp[10] = 36（3+3+4）
        return dp[n];
    }
}
