# LeetCode 733 - Flood Fill（图像渲染）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [图像渲染](https://leetcode.cn/problems/flood-fill/) |
| 类别 | DFS/BFS（flood fill） |
| 关联题目 | #200 岛屿数量 · #79 单词搜索 |

---

## 题目描述

有一幅以 `m x n` 的二维整数数组表示的图像 `image`，以及三个整数 `sr`、`sc` 和 `color`。从像素 `image[sr][sc]` 开始，把它以及与它**颜色相同且上下左右连通**的所有像素都改成 `color`，返回渲染后的图像。

示例：

```
示例 1：
输入：image = [[1,1,1],[1,1,0],[1,0,1]], sr = 1, sc = 1, color = 2
输出：[[2,2,2],[2,2,0],[2,0,1]]

示例 2：
输入：image = [[0,0,0],[0,0,0]], sr = 0, sc = 0, color = 0
输出：[[0,0,0],[0,0,0]]
```

约束：

- `m == image.length`，`n == image[i].length`
- `1 <= m, n <= 50`
- `0 <= image[i][j], color < 2^16`
- `0 <= sr < m`，`0 <= sc < n`

## 解题思路

这就是经典的 **flood fill（洪水填充）**，本质是从一个起点出发，把一片「颜色相同」的连通区域整体染色。用 DFS 从起点向四个方向扩散即可。

思路拆成三步：

1. 先记下起点原来的颜色 `originColor`，之后只染和它相同的像素；
2. 从起点开始 DFS，往上下左右四个方向走，遇到「越界」或「颜色不是 `originColor`」就停；
3. 遇到颜色等于 `originColor` 的像素，先把它改成 `color`，再继续向四个方向递归。

有一个容易踩的坑：**如果 `originColor` 和 `color` 相等**（示例 2），染色后颜色没变，DFS 会反复进入同一批像素导致死循环。所以代码里加了一个判断 `if (originColor != color)`，只有两者不同才真正开始 DFS。

另一个巧妙的点：染色本身就充当了「已访问」标记——因为被染过的像素颜色变成了 `color`，不再等于 `originColor`，所以不会重复进入，不需要额外的 `visited` 数组。

## 代码实现

```java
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
```

复杂度：时间 O(m × n)（每个像素最多访问一次）；空间 O(m × n)（递归栈深度，最坏整张图都是同一颜色）。

## 关键点

1. **`originColor != color` 判断是必须的**：如果原色和要染的颜色一样，DFS 染完还是原色，会反复进入同一批像素造成无限递归。这个判断把「不需要染」的情况直接跳过。
2. **染色即标记访问**：`image[row][column] = color` 之后，该像素不再等于 `originColor`，下次 DFS 到这里会因 `== originColor` 判断失败而返回，天然形成访问标记，无需额外 `visited` 数组。
3. **越界判断在最前**：DFS 入口先判 `row/column` 是否越界，再判颜色，保证四方向扩散不会越界访问数组。
4. **原地修改、返回原数组**：不新建数组，直接在 `image` 上改，最后返回 `image` 本身。
