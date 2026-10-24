# LeetCode 128 — 最长连续序列

## 题目链接

<https://leetcode.cn/problems/longest-consecutive-sequence/>

## 题目描述

给定一个未排序的整数数组 `nums`，找出其中数字连续的最长序列的长度（不要求序列元素在原数组中相邻）。要求时间复杂度 O(n)。

## 解题思路

核心是用 HashSet 提供 O(1) 的「是否存在」判断，再配合「只从序列起点开始计数」避免重复计算：

1. 先把所有元素丢进 `hashSet`（顺便去重）；
2. 遍历 `hashSet` 的每个数 `tempNumber`，判断它是不是某个连续序列的**起点**——即 `tempNumber - 1` 不在 set 里。如果 `tempNumber - 1` 存在，说明它前面还有数，不是起点，直接 `continue` 跳过；
3. 只对「起点」向后扩展：`while (hashSet.contains(tempNumber + 1))` 不断 `+1`，统计这条连续序列的长度 `maxValue`，用它更新全局最大 `resultValue`。

这样每个数最多被「作为起点扩展」访问一次，整体 O(n)。

## 代码

```java
package gldailycode.hash;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Leetcode_128 {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int resultValue = 1;
        Set<Integer> hashSet = new HashSet<>();
        for (int index = 0; index < nums.length; index++) {
            hashSet.add(nums[index]);
        }
        
        for (int tempNumber : hashSet) {
            if (hashSet.contains(tempNumber - 1)) {
                continue;
            }

            int maxValue = 1;
            while(hashSet.contains(tempNumber + 1)) {
                tempNumber += 1;
                maxValue += 1;
                resultValue = Math.max(maxValue, resultValue);
            }
        }

        return resultValue;
    }
}
```

## 关键点

- 「只从起点扩展」是 O(n) 的关键：`tempNumber - 1` 在 set 里就跳过，保证每个连续序列只被它的最小元素统计一次，不会重复数。
- `resultValue` 初始 1：只要有元素，最短连续序列长度就是 1（单元素也算）。
- HashSet 去重后，重复元素不会干扰计数（如 `[5,5,5]` 只有一个 5）。
- 复杂度：O(n) 时间、O(n) 空间。
