# LeetCode 977 - Squares of a Sorted Array（有序数组的平方）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [有序数组的平方](https://leetcode.cn/problems/squares-of-a-sorted-array/) |
| 类别 | 数组 · 双指针 |
| 关联题目 | #88 合并两个有序数组、#283 移动零、#26 删除有序数组中的重复项 |

---

## 题目描述

给你一个按**非递减顺序**排序的整数数组 `nums`，返回每个数字的平方组成的新数组，要求也按**非递减顺序**排序。

### 示例

```
输入：nums = [-4,-1,0,3,10]
输出：[0,1,9,16,100]
解释：平方后数组变为 [16,1,0,9,100]，排序后变为 [0,1,9,16,100]
```

```
输入：nums = [-7,-3,2,3,11]
输出：[4,9,9,9,121]
```

### 约束

- `1 <= nums.length <= 10^4`
- `-10^4 <= nums[i] <= 10^4`
- `nums` 已按非递减顺序排序

---

## 解题思路

### 核心思想：平方后「两端大、中间小」，双指针从两端向中间收，逆序填充

原数组是非递减的，可能同时包含负数、零和正数。平方后，绝对值越大的元素平方越大，而**绝对值最大的元素一定在数组两端**——负数的绝对值大意味着它靠左，正数的绝对值大意味着它靠右。所以平方后的数组天然是「两端大、中间小」的形状：

```
原数组：  [-4, -1, 0, 3, 10]      （非递减，两端绝对值最大）
平方后：  [16,  1, 0, 9, 100]      （两端大、中间小）
结果：    [ 0,  1, 9, 16, 100]     （重新非递减）
```

于是可以开左右两个指针 `beginIndex`、`endIndex`，每次比较两端元素的平方：

- 谁大，就把谁放进结果数组的**末尾**（用 `resultNumsIndex` 从 `length - 1` 往前填）；
- 放哪端，哪端的指针就向中间收缩一步。

因为每次放进末尾的都是当前剩余元素里最大的平方，所以结果数组从后往前是递减、从前往后就是非递减，正好满足要求。

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n) — 左右指针各移动一次，一趟遍历 |
| 空间 | O(n) — 新开结果数组（若不算返回数组则为 O(1) 额外空间） |

---

## 代码实现

### 思路

1. 空数组直接返回（防御性处理，LeetCode 约束保证 `nums.length >= 1`）；
2. `resultNums` 作为结果数组，`resultNumsIndex` 从末尾 `length - 1` 开始；
3. 左右指针 `beginIndex` / `endIndex` 从两端向中间遍历，比较两端平方；
4. 大的平方放入 `resultNums[resultNumsIndex]`，对应指针收缩，`resultNumsIndex` 前移；
5. 两指针相遇即结束，返回 `resultNums`。

### 代码

```java
public int[] sortedSquares(int[] nums) {
    if (nums == null || nums.length == 0) {
        return nums;
    }

    // 平方后最大值只可能出现在原数组两端，结果数组从后往前填
    int[] resultNums = new int[nums.length];
    int resultNumsIndex = nums.length - 1;

    int beginIndex = 0;
    int endIndex = nums.length - 1;
    while (beginIndex <= endIndex) {
        int beginNum = nums[beginIndex] * nums[beginIndex];
        int endNum = nums[endIndex] * nums[endIndex];
        // 两端平方大的那个放到结果末尾，对应指针向内收缩
        if (beginNum > endNum) {
            beginIndex++;
            resultNums[resultNumsIndex--] = beginNum;
        } else {
            endIndex--;
            resultNums[resultNumsIndex--] = endNum;
        }
    }

    return resultNums;
}
```

---

## 关键点

1. **为什么必须从两端向中间、而不是从左往右**：平方后最大值在两端、最小值在中间，从左往右扫无法确定下一个该放谁。只有左右指针同时从两端取「当前剩余的最大平方」，配合从末尾逆序填充，才能一趟 O(n) 排好序。若先全平方再排序则退化成 O(n log n)。

2. **`resultNumsIndex` 逆序填充是精髓**：结果数组从 `length - 1` 开始往前写，每写一个就 `resultNumsIndex--`。这样「每次放当前最大」天然得到最终非递减顺序，无需再调整位置。

3. **指针只动被取走的那端**：`beginNum > endNum` 时取左边、`beginIndex++`；否则取右边、`endIndex--`。每轮恰好消费一个元素，循环总次数就是 n，不会多算漏算。

4. **`beginNum > endNum` 用严格大于**：相等时走 `else` 取右端，此时两端平方相同，取哪端结果都一样，不影响非递减性质。

5. **`nums == null || nums.length == 0` 特判**：防御性处理空输入直接返回，避免对空数组建索引越界。LeetCode 约束里 `nums.length >= 1`，这个判断在实际评测中不会触发，但保留它更稳健。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#88](https://leetcode.cn/problems/merge-sorted-array/) | 合并两个有序数组 | 同为「从后往前」逆向双指针，利用尾部空闲位置，本题利用「两端最大」的性质 |
| [#283](https://leetcode.cn/problems/move-zeroes/) | 移动零 | 同向双指针（快慢指针），一个遍历一个记录非零写入位置 |
| [#26](https://leetcode.cn/problems/remove-duplicates-from-sorted-array/) | 删除有序数组中的重复项 | 同向双指针，快指针扫描、慢指针记录去重后写入位置 |
