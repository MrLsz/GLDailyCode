# LeetCode 491 — 非递减子序列

## 题目链接

<https://leetcode.cn/problems/non-decreasing-subsequences/>

## 题目描述

给定一个整数数组 `nums`，找出所有**不同的**非递减子序列（长度至少为 2），返回结果列表。子序列要求保持原数组中的相对顺序，且每个子序列内部元素非递减。

## 解题思路

这是回溯求子集/子序列的变种，两个约束决定了写法：

1. **不能排序**——子序列要保序，排序会破坏原顺序，所以去重不能用「排序 + 相邻相等跳过」的老套路；
2. **要非递减**——每一步选数时，新选的数不能小于当前 `pathList` 的最后一个数。

回溯骨架：

- **收集时机**：`pathList.size() > 1` 就把当前路径收集进结果。注意这里**不 return**——子序列可以继续往后延伸，所以收集完还要继续递归。
- **层内去重**：每层递归新建一个 `usedNumSet`，记录本层已经用过的值。因为不能排序，同一层里重复的值（如 `[4,6,7,7]` 里的两个 7）用 `usedNumSet.contains` 跳过，避免产生重复子序列。这个 set 是**每层独立**的，只拦「同一层的重复值」，不拦「不同层的相同值」。
- **非递减剪枝**：`pathList` 非空且 `pathList` 末尾 > `nums[index]` 时跳过，保证选进来的数不破坏非递减。
- **递归传 `index + 1`**：每个元素只选一次，从当前下标之后继续选。

## 代码

```java
package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Leetcode_491 {
    // nums = [4,6,7,7]
    // 输出：[[4,6],[4,6,7],[4,6,7,7],[4,7],[4,7,7],[6,7],[6,7,7],[7,7]]
    private List<List<Integer>> resultList = new ArrayList<>();
    public List<List<Integer>> findSubsequences(int[] nums) {
        backtrack(nums, 0, new ArrayList<>());
        return resultList;
    }

    private void backtrack(int[] nums, int step, List<Integer> pathList) {
        if (pathList.size() > 1) {
            resultList.add(new ArrayList<>(pathList));
        }

        Set<Integer> usedNumSet = new HashSet<>();
        for (int index = step; index < nums.length; index++) {
            if (usedNumSet.contains(nums[index]) || (!pathList.isEmpty() && pathList.get(pathList.size() - 1) > nums[index])) {
                continue;
            }

            pathList.add(nums[index]);
            usedNumSet.add(nums[index]);
            backtrack(nums, index + 1, pathList);
            pathList.remove(pathList.size() - 1);
        }
    }
}
```

## 关键点

- **不能排序**，去重只能靠「层内 `usedNumSet`」——每层一个 set，拦同层重复值，且不影响跨层的合法重复（如 `[4,4]` 这种不同层的 4）。
- **收集但不 return**：`pathList.size() > 1` 收集后继续往下递归，才能拿到更长后缀的子序列。
- 非递减剪枝用 `pathList` 末尾值判断：`pathList.get(size-1) > nums[index]` 则跳过。
- 复杂度：结果数最坏 O(2^n)（每个元素选/不选），空间 O(n)（递归栈 + 路径）。
