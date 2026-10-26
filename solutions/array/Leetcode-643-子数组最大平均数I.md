# Leetcode-643-子数组最大平均数 I

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [子数组最大平均数 I](https://leetcode.cn/problems/maximum-average-subarray-i/) |
| 类别 | 滑动窗口 |
| 关联题目 | #209 长度最小的子数组、#219 存在重复元素 II、#3 无重复字符的最长子串 |

---

## 题目描述

给你一个由 `n` 个元素组成的整数数组 `nums` 和一个整数 `k`。

请你找出平均数最大且长度为 `k` 的连续子数组，并输出该最大平均数。

任何误差小于 `10^-5` 的答案都将被视为正确答案。

示例：

```
输入：nums = [1,12,-5,-6,50,3], k = 4
输出：12.75
解释：最大平均数 (12-5-6+50)/4 = 51/4 = 12.75
```

```
输入：nums = [5], k = 1
输出：5.0
```

约束：

- `n == nums.length`
- `1 <= k <= n <= 10^5`
- `-10^4 <= nums[i] <= 10^4`

## 解题思路

这是「固定窗口滑动窗口」的入门模板题。窗口长度固定为 `k`，要求的是窗口内元素和的**最大值**（平均数等于和除以 k，k 是定值，所以等价于求最大和）。

如果暴力枚举每个窗口、每次都重新求和，是 O(n·k)，会超时。滑动窗口的核心是**复用上一个窗口的和**：窗口右移一位时，只需「加上新进窗口的元素、减去滑出窗口的元素」，不用重新累加整段。

具体做法，维护一个「左边界」`beginIndex` 和累计和 `totalSum`：

1. 遍历数组，累加 `totalSum += nums[index]`；
2. 当窗口长度达到 k（`index - beginIndex == k`）后，每再进一个元素，就要同步减去左端元素 `nums[beginIndex]` 并让 `beginIndex` 右移一位，保持窗口大小恒为 k；
3. 每次窗口恰好是 k 个元素时，用 `totalSum` 更新最大和 `resultValue`。

以 `nums = [1,12,-5,-6,50,3], k = 4` 为例：

```text
index=0: totalSum=1,          窗口长度 1，未满
index=1: totalSum=13,         长度 2
index=2: totalSum=8,          长度 3
index=3: totalSum=2,          长度 4（1+12-5-6），resultValue=2
index=4: 先加 50 → 52，再减 nums[0]=1 → 51，beginIndex=1，窗口 [12,-5,-6,50]=51，resultValue=51
index=5: 先加 3 → 54，再减 nums[1]=12 → 42，beginIndex=2，窗口 [-5,-6,50,3]=42，resultValue=51
结果 51 / 4 = 12.75
```

细节上，`resultValue` 用 `long` 存储：k 最大 10^5、元素最大 10^4，窗口和最大可达 10^9，刚好超过 `int` 上限（2.1×10^9 附近），用 `long` 更稳妥。最后 `resultValue * 1.0 / k` 把整数和转成 double 平均数返回。

复杂度：时间 O(n)（每个元素只进出窗口各一次）；空间 O(1)（常数变量）。

## 代码实现

```java
package gldailycode.array;

public class Leetcode_643 {
// 输入：nums = [1, 12 ,-5 ,-6, 50, 3], k = 4
// 输出：12.75
// 解释：最大平均数 (12-5-6+50)/4 = 51/4 = 12.75

    public double findMaxAverage(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        long resultValue = Integer.MIN_VALUE;
        long totalSum = 0;

        int beginIndex = 0;
        for (int index = 0; index < nums.length; index++) {
            if (index - beginIndex < k) {
                totalSum += nums[index];
            } else {
                totalSum += nums[index];
                totalSum -= nums[beginIndex];

                beginIndex++;
            }

            if (index - beginIndex  == k) {
                resultValue = Math.max(resultValue, totalSum);
            }
        }

        return  resultValue * 1.0 / k;
    }
}
```

## 关键点

1. **固定窗口的核心是「进一个、出一个」**：窗口右移时 `totalSum += nums[index]` 再 `totalSum -= nums[beginIndex]`，只做两次加减就得到新窗口和，把求和的 O(k) 摊成 O(1)。
2. **求最大平均数 = 求最大和**：k 是定值，平均数 `sum / k` 与 `sum` 单调同向，直接比 `sum` 即可，最后统一除 k。
3. **用 `long` 存累加和**：`k` 与元素值上限相乘可能超过 `int` 上限，`long` 避免溢出。
4. **`resultValue` 初始化为 `Integer.MIN_VALUE`**：处理元素为负、和可能为负的情况（如全负数数组），不能用 0 当初始值，否则会错误返回 0。
5. **窗口边界判断**：代码里 `index - beginIndex < k` 表示窗口还没满、只加不减；`index - beginIndex == k` 表示恰好凑满 k 个元素、可以更新最大和。`beginIndex` 只在窗口满后右移，保证窗口长度恒为 k。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #209 | 长度最小的子数组 | 窗口长度**不固定**，按条件伸缩（变长滑动窗口） |
| #219 | 存在重复元素 II | 固定窗口 + 判重，窗口内容从「和」换成「是否存在重复」 |
| #3 | 无重复字符的最长子串 | 变长滑动窗口 + 哈希表，窗口按「无重复」伸缩 |
