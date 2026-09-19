package gldailycode.dp;

public class Leetcode_474 {

    public int findMaxForm(String[] strs, int m, int n) {
        // ① dp[i][j] 表示：使用 i 个 0 和 j 个 1，最多能组成的子集大小（字符串个数）
        // ② 递推公式：dp[i][j] = max(dp[i][j], dp[i - zeroCount][j - oneCount] + 1)
        //    当前字符串要么不选（保持 dp[i][j]），要么选（消耗 zeroCount 个 0、oneCount 个 1，长度 +1）
        int[][] dp = new int[m + 1][n + 1];

        // 外层遍历每个字符串（物品），先统计它含有的 0 和 1 的数量
        for (int k = 0; k < strs.length; k++) {
            int oneCount = 0;
            int zeroCount = 0;
            for (int index = 0; index < strs[k].length(); index++) {
                if (strs[k].charAt(index) == '0') {
                    zeroCount++;
                } else {
                    oneCount++;
                }
            }

            // ③ 初始化：int[][] 默认全 0，表示 0 个 0、0 个 1 时子集大小为 0
            // ④ 遍历顺序：外层物品正序；内层两个容量维度都倒序（01 背包，避免同一字符串被重复使用）
            for (int i = m; i >= zeroCount; i--) {
                for (int j = n; j >= oneCount; j--) {
                    dp[i][j] = Math.max(dp[i][j], dp[i - zeroCount][j - oneCount] + 1);
                }
            }
        }

        // ⑤ 举例推导：dp[m][n] 即用满 m 个 0、n 个 1 时能组成的最大子集大小
        return dp[m][n];
    }
}
