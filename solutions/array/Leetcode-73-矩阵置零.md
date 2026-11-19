# LeetCode 73 - Set Matrix Zeroes（矩阵置零）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [矩阵置零](https://leetcode.cn/problems/set-matrix-zeroes/) |
| 类别 | 数组 · 矩阵 |
| 关联题目 | #48 旋转图像 · #289 生命游戏 · #54 螺旋矩阵 |

---

## 题目描述

给定一个 `m x n` 的矩阵，如果一个元素为 `0`，则将其所在行和列的所有元素都设为 `0`。请使用**原地**算法。

### 示例

```
输入：matrix = [[1,1,1],[1,0,1],[1,1,1]]
输出：[[1,0,1],[0,0,0],[1,0,1]]
```

```
输入：matrix = [[0,1,2,0],[3,4,5,2],[1,3,1,5]]
输出：[[0,0,0,0],[0,4,5,0],[0,3,1,0]]
```

### 约束

- `m == matrix.length`
- `n == matrix[0].length`
- `1 <= m, n <= 200`
- `-2^31 <= matrix[i][j] <= 2^31 - 1`

---

## 解题思路

### 核心思想：行内即时置零 + 用 Set 记录列、延迟统一置零

「把 0 所在行列整行整列清零」最怕的是**边扫边改**——前面刚清掉的行列，会干扰后面「这个位置原本是不是 0」的判断。本题分两阶段规避这个干扰：

1. **第一阶段（扫行）**：逐行扫描，用一个 `HashSet` 记录「哪些列出现了 0」。若某一行内有 0，扫描完这一行后**立刻**用 `Arrays.fill` 把整行清零。
2. **第二阶段（扫列）**：所有行扫完后，再根据 `recordSet` 里记下的列号，把这些列逐列清零。

行可以即时清零，是因为「这一行是否有 0」在扫描完这一行时已经确定，先清掉不会影响后续行的判断；列必须延迟，是因为某列是否要清零，要等所有行都扫完才能集齐信息，所以先用 `Set` 攒着，最后统一处理。

```
matrix = [[1,1,1],
          [1,0,1],
          [1,1,1]]

第一行：无 0，不动              → [1,1,1]
第二行：有 0（列 1），记录列 1  → 整行清零 [0,0,0]
第三行：无 0，不动              → [1,1,1]

recordSet = {1}，把第 1 列清零  → [[1,0,1],[0,0,0],[1,0,1]]
```

---

## 代码实现

### 思路

1. `recordSet` 记录出现 `0` 的列号；
2. 逐行遍历：`needResetFlag` 标记本行是否含 `0`，遇到 `0` 就置 `true` 并把列号加入 `recordSet`；行遍历结束后，若 `needResetFlag` 为真则 `Arrays.fill` 整行清零；
3. 遍历完所有行后，遍历 `recordSet`，把每个记录列从上到下清零。

### 代码

```java
public void setZeroes(int[][] matrix) {
    Set<Integer> recordSet = new HashSet<>();
    for (int outIndex = 0; outIndex < matrix.length; outIndex++) {
        boolean needResetFlag = false;
        for (int innerIndex = 0; innerIndex < matrix[0].length; innerIndex++) {
            if (matrix[outIndex][innerIndex] == 0) {
                needResetFlag = true;
                recordSet.add(innerIndex);
            }
        }

        if (needResetFlag) {
            Arrays.fill(matrix[outIndex], 0);
        }
    }

    for (int targetIndex : recordSet) {
        for (int index = 0; index < matrix.length; index++) {
            matrix[index][targetIndex] = 0;
        }
    }
}
```

### 复杂度

- **时间 O(m·n)**：第一阶段逐行扫描 `O(m·n)`；第二阶段每个记录列遍历一次所有行，最坏 `O(n·m)`。整体仍是 `O(m·n)`。
- **空间 O(n)**：`recordSet` 最多记录 `n` 个列号（每列都有 0 时）。

---

## 关键点

1. **「行即时清零、列延迟清零」的两阶段设计**：行的结果在扫完本行即确定，先清无害；列的结果要等全部行扫完才集齐，所以用 `Set` 暂存、最后统一处理。正是这个先后顺序避免了「边扫边改」导致后续元素被误判。

2. **`Arrays.fill` 必须放在内层循环之后**：如果扫到 0 就立刻 `fill` 整行，会把这一行后面还没扫到的 `0` 也一并清成 `0`——虽然清成 `0` 的值不影响「本行有 0」的结论，但会**漏掉这些列号**，导致 `recordSet` 少记列。把 `fill` 放到内层循环结束后，能保证本行所有 `0` 的列号都已登记。

3. **`HashSet` 去重**：同一列可能被多行重复标记，`Set` 自动去重，第二阶段不会对同一列重复清零。

4. **空间是 O(n) 而非 O(1)**：本题进阶要求常量空间（利用矩阵第一行第一列本身做标记），本实现用 `HashSet` 记录列号，空间 `O(n)`。这是完全合法的解法——题目只要求「原地」（即返回结果复用原矩阵），`O(mn)` 额外空间才是明确不推荐的。

5. **`needResetFlag` 不能省**：它把「本行是否含 0」从「本行是否要清零」解耦出来——含 0 才清零，且清零动作延迟到行扫描结束，保证列号完整登记后再动这一行。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#289](https://leetcode.cn/problems/game-of-life/) | 生命游戏 | 同为「原地更新、避免污染后续判断」，用状态编码（如 2 表示「原来活现在死」）区分新旧状态 |
| [#48](https://leetcode.cn/problems/rotate-image/) | 旋转图像 | 同为矩阵原地变换，但操作是旋转而非清零，靠「先转置再翻转」等组合步骤实现原地 |
| [#54](https://leetcode.cn/problems/spiral-matrix/) | 螺旋矩阵 | 同为矩阵遍历，但按螺旋顺序输出，用边界收缩控制遍历方向 |
