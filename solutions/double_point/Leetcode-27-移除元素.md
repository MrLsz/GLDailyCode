# LeetCode 27 — 移除元素

## 题目链接

<https://leetcode.cn/problems/remove-element/>

## 题目描述

给定一个数组 `nums` 和一个值 `val`，原地移除所有等于 `val` 的元素，并返回移除后数组的新长度。要求不使用额外数组空间，原地修改输入数组，元素的顺序可以改变，超出新长度后面的元素不用管。

## 解题思路

用快慢双指针一趟扫描：

- `targetIndex` 是慢指针，指向「下一个应该写入的位置」，也最终等于「保留的元素个数」；
- `index` 是快指针，从头到尾遍历原数组。

遇到 `nums[index] != val` 时，说明这个元素要保留，把它搬到 `nums[targetIndex]`，`targetIndex` 前进一步；遇到等于 `val` 的元素则直接跳过。

遍历结束，`targetIndex` 之前就是所有保留元素，返回 `targetIndex` 即新长度。

## 代码

```java
package gldailycode.double_point;

public class Leetcode_27 {
    public int removeElement(int[] nums, int val) {

        int targetIndex = 0;
        for (int index = 0; index < nums.length; index++) {
            if (nums[index] != val) {
                nums[targetIndex] = nums[index];
                targetIndex++;
            }
        }

        return targetIndex;
    }
}
```

## 关键点

- `targetIndex` 一肩挑两职：既是慢指针（写入位置），又是最终返回的长度，遍历完直接返回即可。
- 原地覆盖：等于 `val` 的元素会被后续的保留元素覆盖，无需真正删除，也不必关心数组尾部的残留。
- 复杂度：O(n) 时间（单次遍历）、O(1) 空间（原地，无额外数组）。
