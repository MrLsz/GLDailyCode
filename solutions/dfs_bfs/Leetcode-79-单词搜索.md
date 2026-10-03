# LeetCode 79 - Word Search（单词搜索）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | https://leetcode.cn/problems/word-search/ |
| 类别 | DFS / 回溯 |
| 关联题目 | #212 单词搜索 II, #130 被围绕的区域, #200 岛屿数量 |

---

## 题目描述

给定一个 `m x n` 二维字符网格 `board` 和一个字符串单词 `word`。如果 `word` 存在于网格中，返回 `true`；否则，返回 `false`。

单词必须按照字母顺序，通过**相邻**的单元格内的字母构成，其中「相邻」单元格是那些水平相邻或垂直相邻的单元格。同一个单元格内的字母**不允许被重复使用**。

### 示例

```
输入：board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
输出：true

输入：board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "SEE"
输出：true

输入：board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCB"
输出：false
```

### 约束

- `m == board.length`
- `n == board[i].length`
- `1 <= m, n <= 6`
- `1 <= word.length <= 15`
- `board` 和 `word` 仅由**大小写英文字母**组成

---

## 解题思路

### 核心思想：回溯 DFS

把网格看成图，每个格子是一个节点，上下左右相邻格子之间有边。问题转化为：是否存在一条路径，其经过的字符恰好拼成 `word`，且路径不重复经过同一个格子。

这是一个典型的**回溯**问题。外层枚举每个格子作为起点，内层用 DFS 逐字符匹配，走不通就撤销当前选择（回溯）尝试别的方向。

```
遍历每个格子 (i, j):
  如果 board[i][j] == word[0]:
      dfs(i, j, 0) 为 true 则直接返回 true

dfs(i, j, k):            // 已匹配 word 的前 k 个字符
  k == word.length → 全部匹配成功，返回 true
  越界 → 返回 false
  board[i][j] != word[k] → 当前格字符不匹配，返回 false
  标记当前格已访问
  依次向 上/下/左/右 递归 dfs(..., k+1)
  撤销标记（回溯）
  返回四个方向的或运算结果
```

### 回溯三要素

1. **选择**：四个方向里挑一个走下去
2. **标记**：`board[i][j] = '0'` 把当前格临时改成非字母字符，避免回头重复使用
3. **撤销**：递归返回后 `board[i][j] = t` 恢复原字符，让别的路径还能走这个格子

> **`'0'` 标记技巧**：题目保证 `board` 只含大小写英文字母，因此用 `'0'` 作占位不会和任何真实字符冲突，省去了单独的 `visited[][]` 数组，原地标记、原地恢复。

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(m × n × 3^L) — 起点有 m×n 个；每个字符有 4 个方向，但除了第一个字符外只有 3 个「前进」方向（不能走回头路），L 为单词长度 |
| 空间 | O(L) — 递归栈深度最坏等于单词长度；标记是原地做的，无额外 O(m×n) 空间 |

---

## 代码实现

### Java

```java
package gldailycode.dfs_bfs;

public class Leetcode_79 {
    public boolean exist(char[][] board, String word) {
        if (board == null || board.length == 0 || word == null || word.isEmpty()) {
            return false;
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (dfs(board, word, i, j, 0)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private boolean dfs(char[][] board, String word, int i, int j, int k) {
        if (k == word.length()) {
            return true;
        }

        if (i < 0 || j < 0 || i >= board.length || j >= board[i].length) {
            return false;
        }

        if (word.charAt(k) != board[i][j]) {
            return false;
        }

        char t = board[i][j];
        board[i][j] = '0';
        boolean isFind = dfs(board, word, i - 1, j, k + 1) 
                        || dfs(board, word, i + 1, j, k + 1) 
                        || dfs(board, word, i, j - 1, k + 1) 
                        || dfs(board, word, i, j + 1, k + 1);
        board[i][j] = t;
        return isFind;
    }
}
```

**写法要点**：

- `dfs` 的三个终止条件顺序：先判「匹配完成」再判「越界」最后判「字符不匹配」——`k == word.length()` 必须最先判断，否则最后一个字符匹配后还会继续走，`word.charAt(k)` 会越界
- 标记 `board[i][j] = '0'` 必须在递归前执行，否则相邻格子会回头走回当前格，形成死循环
- `board[i][j] = t` 恢复必须放在递归返回后，无论成功还是失败都要恢复——这里用 `isFind` 接住结果再统一恢复，保证所有分支都能回到原状态
- 四个方向的 `||` 短路：任一方向匹配成功即返回 `true`，不再尝试剩余方向

---

## 关键点总结

1. **枚举起点 + DFS**：每个格子都可能是路径起点，外层双重循环逐个尝试
2. **回溯的本质**：做出选择 → 递归深入 → 撤销选择。`board[i][j] = t` 就是撤销动作
3. **原地标记**：用 `'0'` 占位代替 `visited[][]`，省空间且代码简洁（题目保证输入不含 `'0'`）
4. **终止顺序**：`k == word.length()` 最先判断，避免 `word.charAt(k)` 下标越界
5. **复杂度认知**：指数级 `3^L`，但 m、n、L 都很小（≤ 6、≤ 15），足以通过；这也是回溯题的典型特征
