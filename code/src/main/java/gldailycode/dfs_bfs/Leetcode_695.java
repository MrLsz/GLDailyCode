package gldailycode.dfs_bfs;

public class Leetcode_695 {
    public int maxAreaOfIsland(int[][] grid) {
        if (grid == null) {
            return 0;
        }

        int result = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
               result = Math.max(dfs(grid, i, j), result);
            }
        }

        return result;
    }

    private int dfs(int[][] grid, int i, int j) {
        if (grid == null || i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] == 0) {
            return 0;
        }

        int ans = 1;
        grid[i][j] = 0;
        ans += dfs(grid, i - 1, j);
        ans += dfs(grid, i + 1, j);
        ans += dfs(grid, i, j - 1);
        ans += dfs(grid, i, j + 1);
        return ans;
    }
}
