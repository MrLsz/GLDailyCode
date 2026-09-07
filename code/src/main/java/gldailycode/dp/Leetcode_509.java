package gldailycode.dp;

public class Leetcode_509 {
    public int fib(int n) {
        // ① dp[i]：第 i 个斐波那契数 F(i)
        // ② 递推公式：dp[i] = dp[i - 1] + dp[i - 2]
        // ③ 初始化：dp[0] = 0, dp[1] = 1
        // ④ 遍历顺序：i 从 2 到 n 正序（依赖前两项）
        if (n <= 1) {
            return n; // F(0)=0, F(1)=1
        }

        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        for (int index = 2; index <= n; index++) {
            dp[index] = dp[index - 1] + dp[index - 2];
        }

        // ⑤ 举例推导：n=5 -> dp = [0,1,1,2,3,5]，返回 dp[5] = 5
        return dp[n];
    }
}
