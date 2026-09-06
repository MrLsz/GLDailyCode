# Leetcode 494 - 目标和

| 难度 | 链接 | 类别 | 关联题目 |
|------|------|------|----------|
| Medium | [494. 目标和](https://leetcode.cn/problems/target-sum/) | DP | #416 / #518 / #377 |

---

## 题目描述

给你一个非负整数数组 `nums` 和一个整数 `target`。向数组中的每个整数前添加 `'+'` 或 `'-'`，然后串联起所有整数，可以构造一个**表达式**。返回可以通过上述方法构造的、运算结果等于 `target` 的不同**表达式**的数目。

**示例 1**：

```
输入：nums = [1,1,1,1,1], target = 3
输出：5
解释：一共有 5 种方法让最终目标和为 3。
-1 + 1 + 1 + 1 + 1 = 3
+1 - 1 + 1 + 1 + 1 = 3
+1 + 1 - 1 + 1 + 1 = 3
+1 + 1 + 1 - 1 + 1 = 3
+1 + 1 + 1 + 1 - 1 = 3
```

**示例 2**：

```
输入：nums = [1], target = 1
输出：1
```

**约束**：

- `1 <= nums.length <= 20`
- `0 <= nums[i] <= 1000`
- `0 <= sum(nums[i]) <= 1000`
- `-1000 <= target <= 1000`

## 解题思路

### 数学变换：加减分两侧，解出正号集合

每个数要么加正号（记集合为 left），要么加负号（记集合为 right），两个方程联立：

```
left - right = target
left + right = sum
```

两式相加得 **left = (target + sum) / 2**。于是问题一步转化为：

> 从 `nums` 中**选若干个数**（选进 left 的数），凑出和恰好为 `(target + sum) / 2`，有多少种选法？

这就是标准的 **01 背包组合数**问题——和 #416 的计数写法完全同构：`dp[0] = 1`、递推 `dp[j] += dp[j - nums[i]]`、内层**倒序**（每个数只能选一次）。

**无解判断**在转化后顺手就有了：

- `|target| > sum`：left 会算出比 sum 还大的容量，物理上凑不出；
- `(target + sum)` 为**奇数**：left 不是整数——符号怎么摆都凑不出来。

两个条件任一命中直接返回 0，同时保护了 `dp` 数组不被负容量 / 负下标击穿。

以示例 1 验证：sum = 5，target = 3 → targetNum = (3 + 5) / 2 = 4 → 「从五个 1 里选出和为 4 的组合数」= C(5,4) = 5 ✅。

## 代码实现

```java
package gldailycode.dp;

public class Leetcode_494 {
    public int findTargetSumWays(int[] nums, int target) {
        // 数学变换：取正号的集合之和 left = (target + sum) / 2
        int sum = 0;
        for (int index = 0; index < nums.length; index++) {
            sum += nums[index];
        }

        // 无解判断：凑不出（|target| > sum）或 left 不是整数（target+sum 为奇数）
        if (Math.abs(target) > sum || (target + sum) % 2 != 0) {
            return 0;
        }

        // 转化为背包问题：从 nums 中选若干个数，凑出容量 targetNum 的组合数
        int targetNum = (target + sum) / 2;

        // ① dp[j]：凑出容量 j 的组合数（方案数）
        // ② 递推公式：dp[j] += dp[j - nums[i]]（计数型，不是 max 最值型）
        // ③ 初始化：dp[0] = 1（什么都不选是凑出 0 的唯一方案）
        int[] dp = new int[targetNum + 1];
        dp[0] = 1;

        // ④ 遍历顺序：01 背包——物品在外，容量 j 倒序（每个数只能选一次）
        for (int i = 0; i < nums.length; i++) {
            for (int j = targetNum; j >= nums[i]; j--) {
                dp[j] += dp[j - nums[i]];
            }
        }

        // ⑤ 举例推导：nums = [1,1,1,1,1], target = 3 -> targetNum = 4 -> dp[4] = 5
        return dp[targetNum];
    }
}
```

**复杂度**：时间 O(n × targetNum)；空间 O(targetNum)。

## 关键点

1. **`(target + sum) / 2` 的括号不能丢**——原注释写成 `target + sum / 2`，按 Java 运算优先级是 `target + (sum / 2)`，含义完全变了。这是本题最容易写错的一行，联立方程的结果永远是**先加后除**。
2. **递推是「计数型」`+=`，不是「最值型」max**——原注释里的 `dp[j] = Math.max(dp[j], dp[j - nums[i]] + nums[i])` 是「能装的最大容量」写法（#416 另一种解法的痕迹），和本题代码的 `dp[j] += dp[j - nums[i]]` 是两种不同语义。计数型问「几种方案」，最值型问「最优值」，递推形式差一个运算符，注释必须跟代码一致。
3. **无解判断必须在开 dp 数组之前**——若 `(target + sum)` 为奇数或 `|target| > sum` 不拦截，`targetNum` 会是负数或导致 `(target+sum)/2` 向下取整后语义错乱，`new int[targetNum + 1]` 直接抛 `NegativeArraySizeException`。
4. **`dp[0] = 1` 的语义是「空集」**——什么都不选也是凑出 0 的一种方案。这个 1 是所有组合数递推的种子；同时它天然处理了 `targetNum = 0` 的边界（比如 `nums = [0,0]`，每个 0 都可以选正选负，答案 4 = 2²，代码自己就能算对）。
5. **倒序再次是 01 背包生命线**——每个数作为「物品」只能被选进 left 一次，倒序保证 `dp[j - nums[i]]` 用的是上一行的旧值。对照 #518 的正序（硬币可重复用），与你这周写的两道正好凑齐。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #416 | 分割等和子集 | 同款 01 背包计数，target 由 sum/2 直接给出，无数学变换 |
| #518 | 零钱兑换 II | 完全背包组合数：内层正序 vs 本题倒序 |
| #377 | 组合总和 Ⅳ | 同容量计数但求**排列数**：内外层顺序对调 |
| #1049 | 最后一块石头的重量 II | 同款「加减分两侧」变换，求的是最小差值（最值型） |
