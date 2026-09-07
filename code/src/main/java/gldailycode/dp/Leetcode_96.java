package gldailycode.dp;

public class Leetcode_96 {
    public int numTrees(int n) {
        // ① dp[i]：i 个节点能组成的不同二叉搜索树（BST）数量
        // ② 递推公式：dp[i] += dp[j] * dp[i - j - 1]
        //    j 为左子树节点数，i-j-1 为右子树节点数（根节点占 1 个）
        // ③ 初始化：dp[0] = 1（空树 1 种）
        // ④ 遍历顺序：i 从 1 到 n 正序，内层 j 从 0 到 i-1（枚举左子树节点数）
        int[] dp = new int[n + 1];
        dp[0] = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                dp[i] += dp[j] * dp[i - j - 1];
            }
        }

        // ⑤ 举例推导：n=3 -> dp = [1,1,2,5]，返回 dp[3] = 5
        return dp[n];
    }
}
