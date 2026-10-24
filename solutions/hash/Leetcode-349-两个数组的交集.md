# LeetCode 349 — 两个数组的交集

## 题目链接

<https://leetcode.cn/problems/intersection-of-two-arrays/>

## 题目描述

给定两个数组 `nums1` 和 `nums2`，返回它们的交集。结果中的每个元素必须**唯一**（去重），返回顺序不限。

## 解题思路

用 HashSet 求交集，两步：

1. 把 `nums1` 的所有元素放进 `hashSet`（HashSet 天然去重）；
2. 遍历 `nums2`，凡是在 `hashSet` 里出现过的元素，就加入 `resultSet`（同样用 HashSet，保证结果元素唯一）。

最后把 `resultSet` 转成 `int[]` 返回。因为 HashSet 做了两层去重，结果里的每个元素只会出现一次，满足「元素唯一」的要求。

## 代码

```java
package gldailycode.hash;

import java.util.HashSet;
import java.util.Set;

public class Leetcode_349 {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> hashSet = new HashSet<>();
        for (int index = 0; index < nums1.length; index++) {
            hashSet.add(nums1[index]);
        }

        Set<Integer> resultSet = new HashSet<>();
        for (int index = 0; index < nums2.length; index++){
            if (hashSet.contains(nums2[index])) {
                resultSet.add(nums2[index]);
            }
        }  
        
        return resultSet.stream().mapToInt(Integer::intValue).toArray();
    } 
}
```

## 关键点

- 两个 HashSet 各司其职：`hashSet` 记录 `nums1` 的元素，`resultSet` 收集交集并去重，保证每个结果元素唯一。
- `contains` 是 O(1)，整体遍历两个数组，不需要双重循环，避免 O(m×n)。
- `stream().mapToInt(Integer::intValue).toArray()` 把 `Set<Integer>` 转成 `int[]`。
- 复杂度：O(m + n) 时间（m、n 为两数组长度）、O(m + n) 空间（两个 set）。
