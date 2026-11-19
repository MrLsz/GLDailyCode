# LeetCode 485 - Max Consecutive Ones（最大连续 1 的个数）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [最大连续 1 的个数](https://leetcode.cn/problems/max-consecutive-ones/) |
| 类别 | 数组 · 遍历 |
| 关联题目 | #487 最大连续1的个数II · #1004 最大连续1的个数III · #53 最大子数组和 |

---

## 题目描述

给定一个二进制数组 `nums`，计算其中最大连续 `1` 的个数。

### 示例

```
输入：nums = [1,1,0,1,1,1]
输出：3
解释：开头的两位和最后的三位都是连续 1，所以最大连续 1 的个数是 3。
```

```
输入：nums = [1,0,1,1,0,1]
输出：2
```

### 约束

- `1 <= nums.length <= 10^5`
- `nums[i]` 不是 `0` 就是 `1`

---

## 解题思路

### 核心思想：一趟遍历，计数「当前连续段」、滚动取最大值

维护两个变量：

- `tempCount`：**当前这一段**连续 `1` 的长度；
- `maxCount`：到目前为止见过的**最长**连续段长度。

遍历数组：遇到 `1` 就 `tempCount++` 并更新 `maxCount`；遇到 `0` 说明当前段结束，先把 `tempCount` 并入 `maxCount`，再把 `tempCount` 归零，等待下一段。

```
nums = [1, 1, 0, 1, 1, 1]

num=1 → tempCount=1  maxCount=1
num=1 → tempCount=2  maxCount=2
num=0 → 段结束       tempCount=0
num=1 → tempCount=1  maxCount=2
num=1 → tempCount=2  maxCount=2
num=1 → tempCount=3  maxCount=3
结束，返回 3
```

关键是「每遇到一个 `1` 就更新最大值」，这样即便数组以 `1` 结尾、后面没有 `0` 来触发「段结束」，最大值也已经实时记录好了。

---

## 代码实现

### 思路

1. `tempCount` 记录当前连续 `1` 的个数，`maxCount` 记录历史最大；
2. 遍历数组：`num == 1` 时 `tempCount++` 并同步更新 `maxCount`；
3. `num == 0` 时先把当前 `tempCount` 并入 `maxCount`，再把 `tempCount` 归零；
4. 返回 `maxCount`。

### 代码

```java
public int findMaxConsecutiveOnes(int[] nums) {
    int tempCount = 0;
    int maxCount = 0;
    for (int num : nums) {
        if (num == 1) {
            tempCount++;
            maxCount = Math.max(maxCount, tempCount);
        } else {
            maxCount = Math.max(maxCount, tempCount);
            tempCount = 0;
        }
    }

    return maxCount;
}
```

### 复杂度

- **时间 O(n)**：一趟线性遍历，每个元素只处理一次。
- **空间 O(1)**：只用了 `tempCount`、`maxCount` 两个 `int` 变量。

---

## 关键点

1. **「遇到 `1` 就更新 `maxCount`」是核心**：这保证了以数组最后一个元素结尾的连续段（如 `[..., 0, 1, 1, 1]`）也能被正确计入——因为循环结束后没有 `0` 再来触发「段结束」的更新，最大值必须在 `tempCount++` 的那一刻就同步更新。

2. **`else` 分支里那次 `maxCount = Math.max(...)` 属于冗余但无害**：因为每遇到一个 `1` 时 `maxCount` 已经包含了当前的 `tempCount`，走到 `else`（遇到 `0`）时 `tempCount` 不可能超过 `maxCount`。这行不影响正确性，删掉结果也完全一样，代码保留原样。

3. **`tempCount = 0` 只在遇到 `0` 时执行**：连续段以 `0` 为边界自然断开。因为 `nums[i]` 只有 `0` 或 `1` 两种取值，`else` 分支等价于「遇到 `0`」，不需要额外判断。

4. **与滑动窗口的区别**：本题 `0` 是硬边界、不可跨越，所以一个计数变量就够；进阶题（#487、#1004）允许「翻转 K 个 `0`」，`0` 不再是硬边界，才需要引入窗口左指针来维持「窗口内 `0` 的个数 ≤ K」。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#487](https://leetcode.cn/problems/max-consecutive-ones-ii/) | 最大连续1的个数II | 允许翻转 **1 个** `0`，`0` 不再是硬边界，需用滑动窗口统计窗口内 `0` 的个数 |
| [#1004](https://leetcode.cn/problems/max-consecutive-ones-iii/) | 最大连续1的个数III | 允许翻转 **K 个** `0`，滑动窗口 + 窗口内 `0` 个数 ≤ K，是本题的通用化版本 |
| [#53](https://leetcode.cn/problems/maximum-subarray/) | 最大子数组和 | 同样是「连续子序列最值」的遍历模式，但维护的是「当前和 vs 历史最大和」，遇负贡献时选择重新起段 |
