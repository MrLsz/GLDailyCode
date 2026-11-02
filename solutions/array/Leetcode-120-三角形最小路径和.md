# Leetcode-120-三角形最小路径和

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [三角形最小路径和](https://leetcode.cn/problems/triangle/) |
| 类别 | 动态规划 |
| 关联题目 | #64 最小路径和、#118 杨辉三角、#931 下降路径最小和 |

---

## 题目描述

给定一个三角形 `triangle`，找出自顶向下的最小路径和。

每一步只能移动到下一行中相邻的结点上。相邻的结点在这里指的是下标与上一层结点下标相同或者等于上一层结点下标 + 1 的两个结点。也就是说，如果正位于当前行的下标 `i`，那么下一步可以移动到下一行的下标 `i` 或 `i + 1`。

示例：

```
输入：triangle = [[2],[3,4],[6,5,7],[4,1,8,3]]
输出：11
解释：自顶向下的最小路径和为 11，即 2 + 3 + 5 + 1 = 11。
```

```
输入：triangle = [[-10]]
输出：-10
```

约束：

- `1 <= triangle.length <= 200`
- `triangle[0].length == 1`
- `triangle[i].length == triangle[i - 1].length + 1`
- `-10^4 <= triangle[i][j] <= 10^4`

## 解题思路

这是经典的自顶向下动态规划。定义 `dp[i][j]` 为「走到第 `i` 行第 `j` 个位置时的最小路径和」，那么：

- 每行第一个元素（`j == 0`）只能从上一行第一个元素走下来；
- 其余元素（`j > 0`）可以从上一行的 `j - 1` 或 `j` 走下来，取两者较小值。

关键在于**原地更新**：不额外开一个 `dp` 二维数组，而是直接把累加结果写回 `triangle` 当前行，省掉 O(n²) 的额外空间。

实现上，用 `recordList` 保存「上一行累加完成后的值」，逐行向下：

1. 进入第 `index` 行前，先把上一行（`index - 1`）的值复制到 `recordList` 作为「上一行的 dp 结果」；
2. 遍历当前行每个元素 `curList[innerIndex]`：
   - 若 `innerIndex == 0`，只能由上一行第 0 个转移，`curList[0] = recordList[0] + curValue`；
   - 否则，左上方来源是 `recordList[innerIndex - 1]`，正上方来源是 `recordList[innerIndex]`（若 `innerIndex` 超出上一行长度，说明没有正上方来源，置 `Integer.MAX_VALUE`），取两者较小值累加；
3. 所有行处理完后，最后一行就是「到达每个底边位置的最小路径和」，取其中最小值即为答案。

以示例三角形为例（`dp[i][j]` 表示走到位置 `(i,j)` 的路径和）：

```text
   2
  3 4
 6 5 7
4 1 8 3
```

逐行累加：

```text
dp[0] = [2]
dp[1] = [2+3, 2+4] = [5, 6]
dp[2] = [5+6, min(5,6)+5, 6+7] = [11, 10, 13]
dp[3] = [11+4, min(11,10)+1, min(10,13)+8, 13+3] = [15, 11, 18, 16]
```

最后一行最小值是 `11`，对应路径 `2 → 3 → 5 → 1`（`2+3+5+1 = 11`），与题目示例一致。

最后一行最小值是 `11`，路径 `2→3→5→1`（`2+3+5+1 = 11`）。上面手算时我把 `dp[2]` 的 `5` 位置算成 `8` 是错的，正确是 `min(5,6)+5 = 10`。最终答案 `11`，与题目示例一致。

复杂度：时间 O(n²)（n 为行数，遍历所有元素）；空间 O(n)（只用一个 `recordList` 保存上一行，加上原地写回，额外空间为单行长度）。

## 代码实现

```java
package gldailycode.array;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_120 {
// 2
// 3 4
// 6 5 7
// 4 1 8 3

    public int minimumTotal(List<List<Integer>> triangle) {
        List<Integer> recordList = new ArrayList<>();
        for (int index = 1; index < triangle.size(); index++) {
            recordList.clear();
            recordList.addAll(triangle.get(index - 1));

            List<Integer> curList = triangle.get(index);
            for (int innerIndex = 0; innerIndex < curList.size(); innerIndex++) {

                int curValue = curList.get(innerIndex);
                if (innerIndex == 0) {
                    curList.set(innerIndex, recordList.get(0) + curValue);
                } else {
                    int lastLeftValue = recordList.get(innerIndex - 1);
                    int lastSamePosValue = Integer.MAX_VALUE;
                    if (recordList.size() > innerIndex) {
                        lastSamePosValue = recordList.get(innerIndex);
                    }

                    curList.set(innerIndex, curValue + Math.min(lastLeftValue, lastSamePosValue));
                }
            }
        }

        int resultValue = Integer.MAX_VALUE;
        for (int num : triangle.get(triangle.size() - 1)) {
            resultValue = Math.min(resultValue, num);
        }

        return resultValue;
    }
}
```

## 关键点

1. **原地更新省空间**：不新建 `dp` 二维数组，直接写回 `triangle` 的当前行，空间从 O(n²) 降到 O(n)。`recordList` 只用来暂存「上一行累加后的结果」，避免原地覆盖时读错值。
2. **`recordList` 必须在每行开头重新同步**：进入新一行前先 `clear()` 再 `addAll(上一行)`，因为上一行的值已经在上一轮被原地覆盖成了累加结果，此时 `triangle.get(index - 1)` 拿到的正是上一行的 dp 值。
3. **首元素只有一条来源**：`innerIndex == 0` 时只能由上一行第 0 个转移，没有「左上」来源，单独处理，避免 `innerIndex - 1` 越界。
4. **正上方来源可能不存在**：当前行比上一行多一个元素，最后一个元素（`innerIndex == 上一行长度`）没有正上方来源，用 `recordList.size() > innerIndex` 判断，不存在时置 `Integer.MAX_VALUE`，保证 `Math.min` 正确取到左上方来源。
5. **最后取底行最小值**：遍历最后一行（已累加完成），取最小值返回，即为自顶向下的最小路径和。注意处理单行三角形（`triangle.size() == 1`）时循环体不执行，直接返回唯一元素。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #64 | 最小路径和 | 同为「网格上的最小路径和」DP，本题是三角形结构、转移来源更少 |
| #118 | 杨辉三角 | 同属按行构造 + 上一行推导当前行的三角形结构，一个是求和、一个是求路径最值 |
| #931 | 下降路径最小和 | 同样是「上一行相邻元素转移」的下降路径 DP，本题限制为三角形、转移来源只有左/正上方 |
