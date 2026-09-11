# Leetcode-35-搜索插入位置

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [搜索插入位置](https://leetcode.cn/problems/search-insert-position/) |
| 类别 | 二分查找 |
| 关联题目 | #704 二分查找、#34 在排序数组中查找元素的第一个和最后一个位置、#69 x 的平方根 |

---

## 题目描述

给定一个排序数组和一个目标值，在数组中找到目标值，并返回其索引。如果目标值不存在于数组中，返回它将会被按顺序插入的位置。

请必须使用时间复杂度为 O(log n) 的算法。

示例：

```
输入: nums = [1,3,5,6], target = 5
输出: 2
```

```
输入: nums = [1,3,5,6], target = 2
输出: 1
```

```
输入: nums = [1,3,5,6], target = 7
输出: 4
```

```
输入: nums = [1,3,5,6], target = 0
输出: 0
```

约束：

- `1 <= nums.length <= 10^4`
- `-10^4 <= nums[i] <= 10^4`
- `nums` 为无重复元素的升序排列数组
- `-10^4 <= target <= 10^4`

## 解题思路

这题是 #704 二分查找的「只改一行」变体：二分框架完全不变，唯一区别是**找不到 `target` 时，不返回 `-1`，而是返回 `leftIndex`**——因为 `leftIndex` 恰好就是 `target` 应该插入的位置。

为什么 `leftIndex` 就是插入位置？看循环退出那一刻的状态：

```
退出条件：leftIndex > rightIndex，即 leftIndex = rightIndex + 1
此时区间 [leftIndex, rightIndex] 已经为空，且必然满足：
  nums[rightIndex] < target < nums[leftIndex]（边界处可能越界，视为 ±∞）
```

也就是说，退出时 `rightIndex` 停在最后一个 `< target` 的元素上，`leftIndex` 停在第一个 `> target` 的元素上，`target` 要插进去的位置正是 `leftIndex`。拿 `nums = [1,3,5,6], target = 2` 走一遍：

```
[1,3,5,6], target=2
left=0, right=3, mid=1, nums[1]=3 > 2 → right=0
left=0, right=0, mid=0, nums[0]=1 < 2 → left=1
left=1 > right=0，退出 → return left=1   ✅ 2 应插在下标 1（3 的位置）
```

## 代码实现

```java
class Solution {
    public int searchInsert(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int leftIndex = 0;
        int rightIndex = nums.length - 1;
        while (leftIndex <= rightIndex) {
            int midIndex = leftIndex + (rightIndex - leftIndex) / 2;
            if (nums[midIndex] == target) {
                return midIndex;
            } else if (nums[midIndex] < target) {
                leftIndex = midIndex + 1;
            } else {
                rightIndex = midIndex - 1;
            }
        }

        return leftIndex;
    }
}
```

复杂度：时间 O(log n)，每轮区间减半；空间 O(1)，只用三个下标变量。

## 关键点

1. **唯一改动是「没找到」的返回值**：二分主体与 #704 一字不差，只有最后的 `return -1` 换成 `return leftIndex`。二分变体题大多如此——框架不动，只调「命中 / 未命中」时的行为。
2. **`leftIndex` 为何是插入位置**：退出时 `leftIndex = rightIndex + 1`，`rightIndex` 指向最后一个 `< target` 的元素、`leftIndex` 指向第一个 `> target` 的元素，`target` 正好卡在两者之间。四个示例（`target` 命中 / 夹在中间 / 比最大还大 / 比最小还小）都能被这个返回值自然覆盖。
3. **`mid` 用防溢出写法**：`leftIndex + (rightIndex - leftIndex) / 2` 等价于 `(leftIndex + rightIndex) / 2`，但后者在 `left + right` 超过 `int` 上限时会溢出。本题约束下 `nums.length <= 10^4` 不会触发，但这是二分题的标准写法，统一用防溢出式。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #704 | 二分查找 | 基础模板，找不到返回 `-1`，本题只把这一处改成返回插入位置 |
| #34 | 在排序数组中查找元素的第一个和最后一个位置 | 有重复元素，要找左、右两个边界 |
| #69 | x 的平方根 | 在整数域上二分逼近 sqrt，返回值同样是「应取的位置」 |
