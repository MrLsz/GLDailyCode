package gldailycode.dp;

public class Leetcode_1143 {
    public int longestCommonSubsequence(String text1, String text2) {
        // dp[i][j] 表示 [0, i - 1] 的 text1 与 [0, j - 1] 的 text2 的最长公共子序列长度

        // 确定递推公式：
        // 如果 text1[i - 1] == text2[j - 1]，dp[i][j] = dp[i - 1][j - 1] + 1
        // 如果不相等，dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1])

        int[][] dp = new int[text1.length() + 1][text2.length() + 1];
        dp[0][0] = 0;

        for (int i = 1; i <= text1.length(); i++) {
            for (int j = 1; j <= text2.length(); j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[text1.length()][text2.length()];
    }
}
