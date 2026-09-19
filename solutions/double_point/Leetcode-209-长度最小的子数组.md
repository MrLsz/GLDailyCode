# LeetCode 209 - Minimum Size Subarray Sum（长度最小的子数组）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [长度最小的子数组](https://leetcode.cn/problems/minimum-size-subarray-sum/) |
| 类别 | 双指针 · 滑动窗口 |
| 关联题目 | #3 无重复字符的最长子串、#76 最小覆盖子串、#904 水果成篮 |

---

## 题目描述

给定一个含有 `n` 个正整数的数组和一个正整数 `target`。

找出该数组中满足其总和**大于等于** `target` 的长度最小的**连续子数组**，并返回其长度。如果不存在符合条件的子数组，返回 `0`。

### 示例

```
输入：target = 7, nums = [2,3,1,2,4,3]
输出：2
解释：子数组 [4,3] 是该条件下的长度最小的子数组。
```

```
输入：target = 4, nums = [1,4,4]
输出：1
```

```
输入：target = 11, nums = [1,1,1,1,1,1,1,1]
输出：0
```

### 约束

- `1 <= target <= 10^9`
- `1 <= nums.length <= 10^5`
- `1 <= nums[i] <= 10^4`

---

## 解题思路

### 核心思想：滑动窗口（同向双指针），窗口和单调所以能线性收缩

本题要「连续子数组」且「和 >= target」，最朴素的想法是枚举所有起点和终点，O(n²) 会超时（`n` 可达 10^5）。因为 `nums` 全是**正整数**，窗口和有一个关键性质：**右边界右扩，和只增不减；左边界左收，和只减不增**。单调性让双指针能一趟扫完：

- 维护一个窗口 `[slowIndex, fastIndex)`，`currentSum` 是它的和；
- 当 `currentSum < target`，说明还不够，**扩大右边界**：`currentSum += nums[fastIndex]; fastIndex++`；
- 当 `currentSum >= target`，说明已经满足，**记录当前长度并收缩左边界**：`resultValue = min(resultValue, fastIndex - slowIndex); currentSum -= nums[slowIndex]; slowIndex++`。

右扩负责「找到满足条件的窗口」，左收负责「在满足条件的前提下把它压到最短」。每个元素最多被右扩时加入一次、被左收时移除一次，整体 O(n)。

以 `target = 7, nums = [2,3,1,2,4,3]` 为例，窗口变化如下：

| 步骤 | 窗口 [slow, fast) | 窗口和 | 动作 | 结果 |
|------|-------------------|--------|------|------|
| 初始 | [0,1) = [2] | 2 | 和 < 7，右扩 | — |
| 1 | [0,2) = [2,3] | 5 | 和 < 7，右扩 | — |
| 2 | [0,3) = [2,3,1] | 6 | 和 < 7，右扩 | — |
| 3 | [0,4) = [2,3,1,2] | 8 | 和 ≥ 7，记录长度 4，左收 | 4 |
| 4 | [1,4) = [3,1,2] | 6 | 和 < 7，右扩 | — |
| 5 | [1,5) = [3,1,2,4] | 10 | 和 ≥ 7，记录长度 4，左收 | 4 |
| 6 | [2,5) = [1,2,4] | 7 | 和 ≥ 7，记录长度 3，左收 | 3 |
| 7 | [3,5) = [2,4] | 6 | 和 < 7，右扩 | — |
| 8 | [3,6) = [2,4,3] | 9 | 右边界到末尾，进入尾部兜底 | — |
| 9 | [4,6) = [4,3] | 7 | 尾部兜底：记录长度 2，左收 | 2 |
| 10 | [5,6) = [3] | 3 | 和 < 7，结束 | 2 |

最终结果 2，对应子数组 `[4,3]`。

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n) — 每个元素最多「右扩加入」和「左收移除」各一次 |
| 空间 | O(1) — 只用了几个指针和累加变量 |

---

## 代码实现

### 思路

1. 空数组直接返回 0（防御性处理）；
2. 初始化窗口 `[slowIndex, fastIndex)`，初始只含 `nums[0]`（`fastIndex = 1`、`currentSum = nums[0]`）；
3. 主循环：和不足 `target` 就右扩，满足 `target` 就记录长度并左收；
4. 尾部兜底循环：主循环因 `fastIndex` 到末尾退出时，窗口和可能仍 `>= target`，继续收缩左边界找更短；
5. `resultValue` 仍是 `Integer.MAX_VALUE` 说明没找到，返回 0，否则返回它。

### 代码

```java
public int minSubArrayLen(int target, int[] nums) {
    if (nums == null || nums.length == 0) {
        return 0;
    }

    // 滑动窗口 [slowIndex, fastIndex)：左闭右开，窗口和 = currentSum
    // 初始只含 nums[0]，故 fastIndex = 1
    int slowIndex = 0;
    int fastIndex = 1;
    int currentSum = nums[0];

    int resultValue = Integer.MAX_VALUE;
    // 主循环：窗口和不足 target 就右扩，满足 target 就记录长度并左收
    while (fastIndex < nums.length && slowIndex < nums.length) {
        if (currentSum < target) {
            currentSum += nums[fastIndex];
            fastIndex++;
        } else {
            resultValue = Math.min(resultValue, fastIndex - slowIndex);
            currentSum -= nums[slowIndex];
            slowIndex++;
        }
    }

    // 右边界到末尾后，窗口和仍可能 >= target，继续收缩左边界找更短
    while (currentSum >= target && slowIndex < nums.length) {
        resultValue = Math.min(resultValue, fastIndex - slowIndex);
        currentSum -= nums[slowIndex];
        slowIndex++;
    }

    return resultValue == Integer.MAX_VALUE ? 0 : resultValue;
}
```

---

## 关键点

1. **为什么能用滑动窗口（同向双指针）**：前提是 `nums` 全是正整数，窗口和随右扩单调增、随左收单调减。若元素含负数，窗口和不再单调，就无法用「不足则右扩、满足则左收」的简单策略，这题也正因如此才限定正整数。

2. **窗口约定 `[slowIndex, fastIndex)` 左闭右开**：长度直接等于 `fastIndex - slowIndex`，不用 `+1`。初始 `fastIndex = 1`、`currentSum = nums[0]`，表示窗口一开始只装着第一个元素，`fastIndex` 始终指向「下一个待加入的元素」。

3. **两个动作交替推进**：`currentSum < target` 时右扩（`fastIndex++`），`currentSum >= target` 时记录并左收（`slowIndex++`）。同一时刻只会执行其中一个，保证每个元素「进一次、出一次」，总复杂度 O(n)。

4. **第二个 while 是尾部兜底，不能省**：主循环条件是 `fastIndex < nums.length`，当右边界已经到末尾、`fastIndex` 等于 `nums.length` 时主循环退出，但此刻窗口和可能仍 `>= target`（例如 `[3,5]` 这种结尾段）。这时必须继续收缩左边界，才能找到以末尾元素结尾的最短窗口，否则会漏掉最优解。

5. **`Integer.MAX_VALUE` 作哨兵**：找不到满足条件的窗口时 `resultValue` 不会被更新，最后用它判断「是否存在」，返回 0 或实际长度。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#3](https://leetcode.cn/problems/longest-substring-without-repeating-characters/) | 无重复字符的最长子串 | 同为滑动窗口，但求「最长」而非「最短」，维护的是无重复字符约束 |
| [#76](https://leetcode.cn/problems/minimum-window-substring/) | 最小覆盖子串 | 滑动窗口 + 哈希计数，找覆盖目标所有字符的最短窗口，进阶版 |
| [#904](https://leetcode.cn/problems/fruit-into-baskets/) | 水果成篮 | 滑动窗口，约束是「窗口内最多两种水果」，求最长连续段 |
