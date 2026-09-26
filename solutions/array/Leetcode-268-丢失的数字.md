# LeetCode 268 - Missing Number（丢失的数字）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [丢失的数字](https://leetcode.cn/problems/missing-number/) |
| 类别 | 数组 · 数学 |

---

## 题目描述

给定一个包含 `[0, n]` 中 `n` 个数的数组 `nums`，找出 `[0, n]` 这个范围内没有出现在数组中的那个数。

### 示例

```
输入：nums = [3,0,1]
输出：2
解释：n = 3，范围是 [0,3] 即 0,1,2,3，缺少 2。
```

```
输入：nums = [0,1]
输出：2
解释：n = 2，范围是 [0,2]，缺少 2。
```

```
输入：nums = [9,6,4,2,3,5,7,0,1]
输出：8
```

### 约束

- `n == nums.length`
- `1 <= n <= 10^4`
- `0 <= nums[i] <= n`
- `nums` 中的所有数字都互不相同

---

## 解题思路

### 核心思想：完整范围的和 − 数组实际和 = 缺失的数字

`0` 到 `n` 一共 `n + 1` 个连续整数，数组里放了其中 `n` 个互不相同的数，只缺一个。只要把「完整范围的和」减去「数组元素的和」，差值就是那个缺失的数字。

```
完整范围：[0, 1, 2, 3]        完整和 = 0 + 1 + 2 + 3 = 6
实际数组：[3, 0, 1]           实际和 = 3 + 0 + 1 = 4
缺失的数 = 6 - 4 = 2
```

不需要排序、不需要哈希表，两个和相减一次就定位。

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n) — 一趟遍历同时累加下标和与元素和 |
| 空间 | O(1) — 只用了两个 `int` 变量 |

---

## 代码实现

### 思路

1. `totalIndexSum` 累加下标 `0..n-1`，循环结束再 `+= nums.length` 补上 `n`，得到完整范围 `[0, n]` 的和；
2. `totalNumSum` 累加数组元素；
3. 返回 `totalIndexSum - totalNumSum`。

### 代码

```java
public int missingNumber(int[] nums) {
    int totalIndexSum = 0;
    int totalNumSum = 0;
    for (int index = 0; index < nums.length; index++) {
        totalIndexSum += index;
        totalNumSum += nums[index];
    }

    totalIndexSum += nums.length;
    return totalIndexSum - totalNumSum;
}
```

---

## 关键点

1. **核心公式**：缺失数 = `0~n` 完整和 − 数组元素和。这是唯一的数学关系，抓住了就一句话解决。

2. **完整和靠「累加下标再补 n」得到**：循环里 `totalIndexSum += index` 累加的是下标 `0..n-1`，循环结束后 `totalIndexSum += nums.length` 把 `n` 也补进去，`totalIndexSum` 最终就是 `0 + 1 + ... + n` 的完整和。

3. **元素互不相同是前提**：正因为 `[0, n]` 里的数在数组中只出现一次、只缺一个，所以「完整和 − 实际和」恰好等于缺失的那一个数。若有重复或缺失多个，差值就不再唯一对应，此法失效。

4. **边界天然覆盖**：缺 `0` 时 `totalNumSum` 恰好是 `1..n` 的和，差为 `0`；缺 `n` 时 `totalNumSum` 是 `0..n-1` 的和，差为 `n`。两种情况都不需要额外特判。

5. **`int` 不会溢出**：`n <= 10^4`，完整和约 `5 * 10^7`，远小于 `int` 上限 `2.1 * 10^9`，`totalIndexSum` 累加全程用 `int` 也安全。
