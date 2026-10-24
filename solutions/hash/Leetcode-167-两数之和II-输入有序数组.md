# LeetCode 167 — 两数之和 II - 输入有序数组

## 题目链接

<https://leetcode.cn/problems/two-sum-ii-input-array-is-sorted/>

## 题目描述

给定一个下标从 1 开始的**非递减有序**整数数组 `numbers` 和一个目标值 `target`，找出两个数使它们之和等于 `target`，返回这两个数的下标（1-based 下标，即数组下标 + 1）。题目保证有且仅有一个答案。

## 解题思路

数组已经有序，用**对撞双指针**一趟扫描：

- `leftIndex` 指向最左（最小），`rightIndex` 指向最右（最大）；
- 算 `totalCount = numbers[leftIndex] + numbers[rightIndex]`：
  - 等于 `target` → 找到答案，返回 `[leftIndex + 1, rightIndex + 1]`；
  - 大于 `target` → 说明和偏大，`rightIndex--`（右指针左移，让和变小）；
  - 小于 `target` → 说明和偏小，`leftIndex++`（左指针右移，让和变大）。

因为数组有序，指针每步都朝唯一正确的方向收缩，两指针相遇前必然找到唯一解。

## 代码

```java
package gldailycode.hash;

import java.util.HashMap;
import java.util.Map;

public class Leetcode_167 {
    public int[] twoSum(int[] numbers, int target) {
        int leftIndex = 0;
        int rightIndex = numbers.length - 1;
        while (leftIndex < rightIndex) {
            int totalCount = numbers[leftIndex] + numbers[rightIndex];
            if (totalCount == target) {
                return new int[]{leftIndex + 1, rightIndex + 1};
            } else if (totalCount > target) {
                rightIndex--;
            } else {
                leftIndex++;
            }
        }

        return null;
    }
}
```

## 关键点

- 依赖「有序」这一条件，才能用「和偏大移右指针、和偏小移左指针」的收缩策略，把暴力的 O(n²) 降到 O(n)。
- 返回的是 1-based 下标，所以下标要 `+1`。
- 两指针始终往中间走，`leftIndex < rightIndex` 保证不会越界，也不会有重复配对。
- 复杂度：O(n) 时间、O(1) 空间。
