package gldailycode.dfs_bfs;

public class Leetcode_733 {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if (image == null || image.length == 0) {
            return null;
        }

        if (sr < 0 || sr >= image.length || sc < 0 || sc >= image[0].length) {
            return null;
        }

       int originColor = image[sr][sc];
         if (originColor != color) {
             dfs(image, sr, sc, originColor, color);
         }
       
        return image;
    }

    private void dfs(int[][] image, int row, int column, int originColor, int color) {
        if (row < 0 || row >= image.length || column < 0 || column >= image[0].length) {
            return;
        }

        if (image[row][column] == originColor) {
            image[row][column] = color;
            dfs(image, row + 1, column, originColor, color);
            dfs(image, row - 1, column, originColor, color);
            dfs(image, row, column + 1, originColor, color);
            dfs(image, row, column - 1, originColor, color);
        }

    }
}
