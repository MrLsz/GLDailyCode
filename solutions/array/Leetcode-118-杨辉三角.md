# Leetcode-118-杨辉三角

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [杨辉三角](https://leetcode.cn/problems/pascals-triangle/) |
| 类别 | 数组 |
| 关联题目 | #119 杨辉三角 II、#120 三角形最小路径和、#62 不同路径 |

---

## 题目描述

给定一个非负整数 `numRows`，生成「杨辉三角」的前 `numRows` 行。

在「杨辉三角」中，每个数是它左上方和右上方的数的和。

示例：

```
输入：numRows = 5
输出：[[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
```

```
输入：numRows = 1
输出：[[1]]
```

约束：

- `1 <= numRows <= 30`

## 解题思路

杨辉三角的构造规则很直观：**每行首尾都是 1，中间的每个数等于上一行相邻两个数之和**。即第 `i` 行的第 `j` 个元素（`0 < j < i`）满足：

```text
result[i][j] = result[i-1][j-1] + result[i-1][j]
```

按行自顶向下构造即可。实现分三步：

1. **边界处理**：`numRows <= 0` 时返回空列表（虽然题目约束 `numRows >= 1`，但防御性判断保持健壮）；
2. **第一行**：先塞入 `[1]`；
3. **逐行构造**：从第 1 行开始（`i = 1` 到 `numRows - 1`），每一行：
   - 取上一行 `prevList = resultList.get(i - 1)`；
   - 新建当前行 `tempList`，先加首元素 `1`；
   - 中间 `j = 1` 到 `i - 1`，填入 `prevList.get(j-1) + prevList.get(j)`；
   - 再加尾元素 `1`。

以 `numRows = 5` 为例：

```text
第 0 行: [1]
第 1 行: 首 1 + 尾 1 = [1,1]
第 2 行: 首 1 + (1+1)=2 + 尾 1 = [1,2,1]
第 3 行: 首 1 + (1+2)=3 + (2+1)=3 + 尾 1 = [1,3,3,1]
第 4 行: 首 1 + (1+3)=4 + (3+3)=6 + (3+1)=4 + 尾 1 = [1,4,6,4,1]
```

复杂度：时间 O(numRows²)（总共 `1+2+...+numRows` 个元素）；空间 O(1)（不计返回值本身占用的空间）。

## 代码实现

```java
package gldailycode.array;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_118 {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> resultList = new ArrayList<>();
        if (numRows <= 0) {
            return resultList;
        }

        resultList.add(List.of(1));

        for(int i = 1; i < numRows; i++) {
            List<Integer> prevList = resultList.get(i - 1);
            List<Integer> tempList = new ArrayList<>();
            tempList.add(1);
            resultList.add(tempList);
            for (int j = 1; j < i; j++) {
                tempList.add(prevList.get(j - 1) + prevList.get(j));
            }
            tempList.add(1);
        }

        return resultList;
        
    }
}
```

## 关键点

1. **首尾固定为 1**：每一行都先 `add(1)`、最后再 `add(1)`，中间用循环填充，天然覆盖「首尾是 1」的规则。
2. **中间元素 = 上一行相邻两项之和**：`prevList.get(j-1) + prevList.get(j)`，这是杨辉三角的核心递推式。`prevList` 是上一行的引用，长度正好比当前行少 1。
3. **`tempList` 先加入 `resultList` 再填充**：因为 `resultList.add(tempList)` 存的是引用，后面继续往 `tempList` 里 `add` 时，`resultList` 里对应的这一行也会同步更新，所以先 add 再填充是没问题的；反过来先填充再 add 也可以，顺序不影响结果。
4. **`List.of(1)` 生成第一行**：`List.of` 是 Java 9+ 的不可变列表便捷写法，适合第一行只有 `[1]` 的场景。
5. **中间循环范围 `j = 1 到 i-1`**：第 `i` 行（0-based）有 `i+1` 个元素，去掉首尾两个 1，中间有 `i-1` 个，对应 `j` 从 1 到 `i-1`。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #119 | 杨辉三角 II | 只求第 `rowIndex` 行，可压缩到 O(k) 空间（倒序更新单行） |
| #120 | 三角形最小路径和 | 同为「三角形 + 上一行推导当前行」结构，本题求路径最值而非生成 |
| #62 | 不同路径 | 递推式 `dp[i][j] = dp[i-1][j] + dp[i][j-1]` 与杨辉三角的「上一行相邻相加」同源 |
