# LeetCode 47 - Permutations II（全排列 II）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [全排列 II](https://leetcode.cn/problems/permutations-ii/) |
| 类别 | 回溯（Backtracking） |
| 关联题目 | #46 全排列 · #40 组合总和 II |

---

## 题目描述

给定一个**可包含重复数字**的序列 `nums`，返回所有**不重复**的全排列。

示例：

```
示例 1：
输入：nums = [1,1,2]
输出：[[1,1,2],[1,2,1],[2,1,1]]

示例 2：
输入：nums = [1,2,3]
输出：[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
```

约束：

- `1 <= nums.length <= 8`
- `-10 <= nums[i] <= 10`

## 解题思路

在 #46 全排列的基础上，本题多了一个难点：**数组里有重复元素**。`nums = [1,1,2]` 里两个 `1` 虽然下标不同，但值相同，直接照搬 #46 会产生重复排列（比如把两个 1 交换位置，得到的排列看起来一样）。

去重思路和 #40 组合总和 II 一致：**先排序让相同值相邻，再用 `HashSet` 做层内去重**。这里用到了两个标记，作用不同、容易混淆，是本题的核心：

1. **`usedFlags` 标记「下标」是否用过**：作用在跨层。它保证同一个元素（同一个下标）不会在排列的不同位置被重复选中，这是所有全排列题都需要的。
2. **`usedSet` 标记「值」在同一层是否选过**：作用在层内。每一层递归新建一个 `HashSet`，若当前层已经选过值为 `x` 的元素，就跳过另一个同值的元素，避免 `[第一个1, 第二个1, 2]` 和 `[第二个1, 第一个1, 2]` 这种重复。

关键理解：`usedFlags` 防的是「同一个元素用两次」，`usedSet` 防的是「同层的两个相同值各选一次」——前者是排列本来就需要的，后者是重复元素额外引入的。

## 代码实现

```java
import java.util.*;

public class Leetcode_47 {
    private List<List<Integer>> resultList = new ArrayList<>();

    public List<List<Integer>> permuteUnique(int[] nums) {
        if (nums == null || nums.length == 0) {
            return resultList;
        }

        Arrays.sort(nums);
        backtrack(nums, new int[nums.length], new ArrayList<>());
        return resultList;
    }

    public void backtrack(int[] nums, int[] usedFlags, List<Integer> pathList) {
        if (pathList.size() == nums.length) {
            resultList.add(new ArrayList<>(pathList));
            return;
        }

        HashSet<Integer> usedSet = new HashSet<>();
        for (int index = 0; index < nums.length; index++) {
            if (usedFlags[index] == 1 || usedSet.contains(nums[index])) {
                continue;
            }

            usedSet.add(nums[index]);
            pathList.add(nums[index]);
            usedFlags[index] = 1;

            backtrack(nums, usedFlags, pathList);

            pathList.remove(pathList.size() - 1);
            usedFlags[index] = 0;
        }
    }
}
```

复杂度：时间 O(n × n!)（最坏 n! 个排列，每个复制 O(n)）；空间 O(n)（`usedFlags` + 递归栈 + 每层 `usedSet`）。

## 关键点

1. **`usedFlags` 和 `usedSet` 各司其职**：`usedFlags[index] == 1` 表示「这个下标已经出现在当前路径里了」，跨层防重复使用；`usedSet.contains(nums[index])` 表示「这个值在当前层已经被选过了」，层内防重复排列。两个条件用 `||` 连接，任一命中都跳过。
2. **排序是 `usedSet` 去重的前提**：`Arrays.sort(nums)` 后相同值相邻，`usedSet` 才能在同一层正确识别出「这个值已经选过」。不排序的话，两个相同值分散在不同位置，层内 HashSet 就拦不住它们。
3. **`usedSet` 每层新建**：它在 `backtrack` 开头 `new HashSet<>()`，只作用于当前层的 `for` 循环，跨层互不干扰，所以 `[1,1,2]` 这种「两个 1 在不同层」的合法排列仍能正常产生。
4. **与 #46 的差异**：#46 元素互不相同，只需 `usedFlags`；#47 有重复元素，需要额外 `usedSet` 做层内去重。这是两题唯一的算法差异。
