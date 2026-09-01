package gldailycode.dp;

public class Leetcode_518 {
    public int change(int amount, int[] coins) {
        // ① dp[i]: 表示填满容量为 i 的背包，共有多少种组合数

        // ② 递推公式: dp[i] += dp[i - coins[j]]
        int[] dp = new int[amount + 1];

        // ③ 初始化: dp[0] = 1（凑出 0 元有 1 种方案：什么都不选），其余默认 0
        dp[0] = 1;

        // ④ 遍历顺序：先遍历物品，再正序遍历背包，相加即为组合数
        for (int i = 0; i < coins.length; i++) {
            for (int j = coins[i]; j <= amount; j++) {
                dp[j] += dp[j - coins[i]];
            }
        }

        // ⑤ 举例推导: amount=5, coins=[1,2,5] -> dp=[1,1,2,2,3,4]，返回 dp[5]=4
        return dp[amount];
    }
}
