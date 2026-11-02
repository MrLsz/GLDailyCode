# LeetCode 34 — 在排序数组中查找元素的第一个和最后一个位置

## 题目链接

<https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/>

## 题目描述

给定一个非递减排序的整数数组 `nums` 和一个目标值 `target`，找出 `target` 在数组中开始和结束的位置。如果数组中不存在 `target`，返回 `[-1, -1]`。要求时间复杂度 O(log n)。

## 解题思路

找「第一个位置」和「最后一个位置」本质是两次二分——找左边界和找右边界，用一个 `findTargetIndex` 配合布尔参数 `findLeftIndex` 统一处理：

- 标准二分取中点 `midIndex = leftIndex + (rightIndex - leftIndex) / 2`（防溢出）；
- 命中 `target` 时，先记下 `targetIndex = midIndex`，然后按方向继续找：
  - `findLeftIndex = true`（找左边界）→ `rightIndex = midIndex - 1`，往左缩，逼近最左边的 `target`；
  - `findLeftIndex = false`（找右边界）→ `leftIndex = midIndex + 1`，往右缩，逼近最右边的 `target`；
- 未命中时按 `nums[midIndex]` 与 `target` 的大小关系正常缩区间；
- 最后 `targetIndex` 就是边界下标，始终没命中则保持初始的 `-1`。

两次调用分别传 `true`、`false`，就得到 `[左边界, 右边界]`。

## 代码

```java
package gldailycode.binary_search;

public class Leetcode_34 {
    public int[] searchRange(int[] nums, int target) {
        return new int[]{
            findTargetIndex(nums, target, true), 
            findTargetIndex(nums, target, false)
        };
    }


    public int findTargetIndex(int[] nums, int target, boolean findLeftIndex) {
        int leftIndex = 0;
        int rightIndex = nums.length - 1;
        int targetIndex = -1;

        while(leftIndex <= rightIndex) {
            int midIndex = leftIndex + (rightIndex - leftIndex) / 2;
            if (nums[midIndex] == target) {
                targetIndex = midIndex;

                if (findLeftIndex) {
                    rightIndex = midIndex - 1;
                } else {
                    leftIndex = midIndex + 1;
                }
                
            } else if (nums[midIndex] > target) {
                rightIndex = midIndex - 1;
            } else {
                leftIndex = midIndex + 1;
            }
        }

        return targetIndex;
    }
}
```

## 关键点

- 用布尔参数 `findLeftIndex` 复用一个二分函数，找左边界时命中也继续 `rightIndex = midIndex - 1` 往左压，找右边界时命中也继续 `leftIndex = midIndex + 1` 往右压，直到区间收敛。
- `targetIndex` 初始 `-1`，只有命中才更新，天然满足「找不到返回 -1」。
- `midIndex = leftIndex + (rightIndex - leftIndex) / 2` 防 `int` 溢出。
- 复杂度：两次二分共 O(log n) 时间、O(1) 空间。
