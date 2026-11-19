# LeetCode 54 - Spiral Matrix（螺旋矩阵）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [螺旋矩阵](https://leetcode.cn/problems/spiral-matrix/) |
| 类别 | 数组 · 矩阵 |
| 关联题目 | #59 螺旋矩阵II · #48 旋转图像 · #73 矩阵置零 |

---

## 题目描述

给你一个 `m` 行 `n` 列的矩阵 `matrix`，请按照**顺时针螺旋顺序**，返回矩阵中的所有元素。

### 示例

```
输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
输出：[1,2,3,6,9,8,7,4,5]
```

```
输入：matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
输出：[1,2,3,4,8,12,11,10,9,5,6,7]
```

### 约束

- `m == matrix.length`
- `n == matrix[i].length`
- `1 <= m, n <= 10`
- `-100 <= matrix[i][j] <= 100`

---

## 解题思路

### 核心思想：四个边界，每走完一条边就收缩一个边界

用 `top`、`bottom`、`left`、`right` 四个变量圈出「当前还没遍历的区域」。顺时针就是固定顺序走四条边：**上 → 右 → 下 → 左**，每走完一条边，就把对应边界往里收一格，直到边界交叉（`top > bottom` 或 `left > right`）。

```
matrix = [[1,2,3],
          [4,5,6],
          [7,8,9]]

走「上」：1 2 3        top 0→1
走「右」：6 9          right 2→1
走「下」：8 7          bottom 2→1
走「左」：4            left 0→1
走「上」：5            top 1→2
边界交叉，结束
输出 [1,2,3,6,9,8,7,4,5]
```

「走一条边、收一个边界」的节奏，保证每次遍历的都是当前区域的最外圈，一圈圈往里剥。

---

## 代码实现

### 思路

1. `top/bottom/left/right` 初始化为矩阵四个方向的最大下标范围；
2. 循环内依次走四条边：
   - **上边**：`left → right` 遍历 `top` 行，然后 `top++`；
   - **右边**：`top → bottom` 遍历 `right` 列，然后 `right--`；
   - **下边**（仅当 `top <= bottom`）：`right → left` 遍历 `bottom` 行，然后 `bottom--`；
   - **左边**（仅当 `left <= right`）：`bottom → top` 遍历 `left` 列，然后 `left++`；
3. 边界交叉时 `while` 退出，返回结果列表。

### 代码

```java
public List<Integer> spiralOrder(int[][] matrix) {
    int m = matrix.length - 1;
    int n = matrix[0].length - 1;

    int top = 0;
    int bottom = m;
    int left = 0;
    int right = n;

    List<Integer> resultList = new ArrayList<>();
    while (top <= bottom && left <= right) {
        for (int index = left; index <= right; index++) {
            resultList.add(matrix[top][index]);
        }
        top++;

        for (int index = top; index <= bottom; index++) {
            resultList.add(matrix[index][right]);
        }
        right--;

        if (top <= bottom) {
            for (int index = right; index >= left; index--) {
                resultList.add(matrix[bottom][index]);
            }
            bottom--;
        }

        if (left <= right) {
            for (int index = bottom; index >= top; index--) {
                resultList.add(matrix[index][left]);
            }
            left++;
        }
    }

    return resultList;
}
```

### 复杂度

- **时间 O(m·n)**：每个元素恰好被访问一次。
- **空间 O(1)**：除返回值 `resultList` 外，只用四个边界变量。

---

## 关键点

1. **四条边、四个方向固定成环**：顺时针就是「上（左→右）→ 右（上→下）→ 下（右→左）→ 左（下→上）」，走完一条边就 `top++/right--/bottom--/left++` 收一格，形成「剥洋葱」的节奏。

2. **下边和左边必须加 `if` 判断**：这是防「单行 / 单列」重复遍历的关键。比如单行矩阵走完「上」后 `top++` 已经越界，若不判 `top <= bottom` 就再走「下」，会把同一行反向重复加一遍。同理单列靠 `left <= right` 保护「左」这条边。

3. **`top`、`bottom` 用 `matrix.length - 1` 初始化**：它们是「下标」，最后一个元素的下标是长度减一，初值必须减一，否则会越界。

4. **边界变量既是遍历范围又是终止条件**：`while (top <= bottom && left <= right)` 中，当任意一对边界交叉即说明全部元素已遍历完，无需单独计数器。

5. **与 `#59` 的关系**：本题是「读」螺旋矩阵，#59 是「写」螺旋矩阵（按 1~n² 依次填充），两者边界收缩的骨架完全相同，只是把「取值加入结果」换成「赋值」。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#59](https://leetcode.cn/problems/spiral-matrix-ii/) | 螺旋矩阵II | 逆向过程：给定 n 生成 1~n² 的螺旋矩阵，边界收缩骨架相同，把「读」换成「写」 |
| [#48](https://leetcode.cn/problems/rotate-image/) | 旋转图像 | 同为矩阵原地变换，但操作是 90° 旋转，靠「转置 + 翻转」而非边界收缩 |
| [#73](https://leetcode.cn/problems/set-matrix-zeroes/) | 矩阵置零 | 同为矩阵遍历，但目标是「0 所在行列清零」，用标记法而非螺旋顺序 |
