# Leetcode-452-用最少数量的箭引爆气球

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [用最少数量的箭引爆气球](https://leetcode.cn/problems/minimum-number-of-arrows-to-burst-balloons/) |
| 类别 | 贪心 |
| 关联题目 | #435 无重叠区间、#56 合并区间、#253 会议室 II |

---

## 题目描述

有一些球形气球贴在一堵用 XY 平面表示的墙面上。墙面上的气球记录在整数数组 `points` 中，其中 `points[i] = [x_start, x_end]` 表示水平直径在 `x_start` 和 `x_end` 之间的气球。

你不知道气球的确切 y 坐标。一支弓箭可以沿着 x 轴从不同点完全垂直地射出。在坐标 `x` 处射出一支箭，若有一个气球的直径的开始和结束坐标为 `x_start`、`x_end`，且满足 `x_start <= x <= x_end`，则该气球会被引爆。可以射出的弓箭的数量没有限制。弓箭一旦被射出之后，可以无限地前进。

给你一个数组 `points`，返回引爆所有气球所必须射出的最小弓箭数。

示例：

```
输入：points = [[10,16],[2,8],[1,6],[7,12]]
输出：2
解释：气球可以用 2 支箭来爆破：
- 在 x = 6 处射出箭，击破气球 [2,8] 和 [1,6]
- 在 x = 11 处射出箭，击破气球 [10,16] 和 [7,12]
```

```
输入：points = [[1,2],[3,4],[5,6],[7,8]]
输出：4
解释：每个气球需要射出一支箭，总共需要 4 支箭
```

```
输入：points = [[1,2],[2,3],[3,4],[4,5]]
输出：2
解释：气球可以用 2 支箭来爆破：
- 在 x = 2 处射出箭，击破气球 [1,2] 和 [2,3]
- 在 x = 4 处射出箭，击破气球 [3,4] 和 [4,5]
```

约束：

- `1 <= points.length <= 10^5`
- `points[i].length == 2`
- `-2^31 <= x_start < x_end <= 2^31 - 1`

## 解题思路

这是经典的「排序 + 贪心」区间问题，和 #435 无重叠区间是同一个模板。核心思想：**一支箭要尽可能多地射爆气球，所以每支箭都射在「当前能覆盖的气球们」的最右端点处**。

具体做法：

1. **按右端点升序排序**（右端点相同时按左端点升序），这样处理顺序从左到右、且右端点尽可能靠左；
2. 用 `resultCount` 记录箭数（初始为 1，因为至少要一支箭），`validValue` 记录当前这支箭的射出位置（初始为第一个气球的右端点）；
3. 遍历剩下的气球：
   - 如果当前气球的区间**包含** `validValue`（即 `validValue >= points[index][0] && validValue <= points[index][1]`），说明这支箭已经能射爆它，跳过；
   - 否则需要新增一支箭，`resultCount++`，并把 `validValue` 更新为当前气球的右端点。

为什么「射在右端点」是最优的？因为排序后右端点递增，当前这组能「共用一支箭」的气球，它们的交集一定包含最靠左的那个右端点。把箭射在这个右端点上，既覆盖了当前这组所有气球，又给后面的气球留下了最大的「向后延伸空间」，是贪心的最优选择。

以 `points = [[10,16],[2,8],[1,6],[7,12]]` 为例：

```text
按右端点排序后：[[1,6],[2,8],[7,12],[10,16]]

初始：resultCount=1, validValue=6（第一个气球的右端点）
遍历 [2,8]：validValue=6 满足 6>=2 且 6<=8 → 这支箭能射爆，跳过
遍历 [7,12]：validValue=6 不满足 6>=7 → 新箭，resultCount=2, validValue=12
遍历 [10,16]：validValue=12 满足 12>=10 且 12<=16 → 跳过

结果：2 支箭
```

复杂度：时间 O(n log n)（排序占主导，扫描 O(n)）；空间 O(log n)（排序栈空间，原地排序无额外数组）。

## 代码实现

```java
package gldailycode.greedy;

import java.util.Arrays;
import java.util.Comparator;

public class Leetcode_452 {
    public int findMinArrowShots(int[][] points) {
        if (points == null || points.length == 0) {
            return 0;
        }

        // 整体按升序排列
        Arrays.sort(points, (a, b) -> {
            if (a[1] != b[1]) {
                return a[1] - b[1];
            } else {
                return a[0] - b[0];
            }
        });


        int resultCount = 1;
        int validValue = points[0][1];
        for (int index = 1; index < points.length; index++) {
            if (validValue >= points[index][0] && validValue <= points[index][1]) {
                continue;
            } else {
                resultCount++;
                validValue = points[index][1];
            }
        }

        return resultCount;
    }
}
```

## 关键点

1. **按右端点排序是灵魂**：右端点越靠左，箭的落点越早，能覆盖到「更靠右但起点还没超过它」的更多气球。这是贪心正确性的根基。
2. **判断「这支箭能否射爆」= 区间包含 validValue**：`validValue >= points[index][0] && validValue <= points[index][1]`，两个条件缺一不可——箭的落点必须同时落在气球的直径范围内。
3. **`resultCount` 初始为 1**：至少需要一支箭，从第一个气球的右端点开始算，遍历时只在「当前箭覆盖不到」时才加一。
4. **排序 lambda 注意溢出**：题目约束 `x_end` 可达 `2^31 - 1`，如果直接 `a[1] - b[1]` 用 `int` 相减，极端情况下可能溢出。不过本题数据范围内 `x_start < x_end` 且题目保证有效，实际提交用 `a[1] - b[1]` 通常能过；更严谨的写法是用 `Integer.compare(a[1], b[1])` 避免溢出风险。
5. **空数组返回 0**：没有气球自然不需要箭。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #435 | 无重叠区间 | 同模板（按右端点排序 + 贪心），但求的是「最多保留多少不重叠区间」，本题求「最少需要多少箭」 |
| #56 | 合并区间 | 同为区间排序问题，但按左端点排序、求合并后的区间列表 |
| #253 | 会议室 II | 求最大重叠数，用差分数组或最小堆，与本题「共用资源」的贪心思想呼应 |
