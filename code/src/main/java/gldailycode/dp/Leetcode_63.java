package gldailycode.dp;

public class Leetcode_63 {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int rows = obstacleGrid.length;
        int cols = obstacleGrid[0].length;

        // ① dp[i][j]：从左上角到达 (i, j) 的路径数量
        // ② 递推公式：无障碍时 dp[i][j] = dp[i-1][j] + dp[i][j-1]；有障碍时 dp[i][j] = 0
        int[][] dp = new int[rows][cols];

        // ③ 初始化：第一列，遇到障碍后其下所有格子都不可达（保持默认 0）
        for (int row = 0; row < rows; row++) {
            if (obstacleGrid[row][0] == 1) {
                break;
            }
            dp[row][0] = 1;
        }
        // 第一行同理：遇到障碍后其右所有格子都不可达
        for (int col = 0; col < cols; col++) {
            if (obstacleGrid[0][col] == 1) {
                break;
            }
            dp[0][col] = 1;
        }

        // ④ 遍历顺序：从左到右、从上到下，保证依赖的格子已算好
        for (int row = 1; row < rows; row++) {
            for (int col = 1; col < cols; col++) {
                if (obstacleGrid[row][col] == 1) {
                    dp[row][col] = 0;
                } else {
                    dp[row][col] = dp[row - 1][col] + dp[row][col - 1];
                }
            }
        }

        // ⑤ 举例推导：obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]] -> dp = [[1,1,1],[1,0,1],[1,1,2]]
        return dp[rows - 1][cols - 1];
    }
}
