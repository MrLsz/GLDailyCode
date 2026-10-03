# LeetCode 40 - Combination Sum II（组合总和 II）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [组合总和 II](https://leetcode.cn/problems/combination-sum-ii/) |
| 类别 | 回溯（Backtracking） |
| 关联题目 | #39 组合总和 · #47 全排列 II |

---

## 题目描述

给定一个**可能包含重复元素**的整数数组 `candidates` 和一个目标整数 `target`，找出 `candidates` 中所有可以使数字和为 `target` 的组合。`candidates` 中的**每个数字在每个组合中只能使用一次**。解集不能包含重复的组合。

示例：

```
示例 1：
输入：candidates = [10,1,2,7,6,1,5], target = 8
输出：[[1,1,6],[1,2,5],[1,7],[2,6]]

示例 2：
输入：candidates = [2,5,2,1,2], target = 5
输出：[[1,2,2],[5]]
```

约束：

- `1 <= candidates.length <= 100`
- `1 <= candidates[i] <= 50`
- `1 <= target <= 30`

## 解题思路

这题比 #39 组合总和多了两个变化：**每个数字只能用一次** + **数组里有重复元素**。两个变化对应两个处理：

1. **每个数字只能用一次**：递归时传 `index + 1`（而不是 #39 的 `index`），保证下一层不会再用当前下标对应的元素。
2. **有重复元素**：`candidates = [1,1,2]` 里两个 `1` 是不同的元素，但选「第一个 1」和选「第二个 1」会得到一模一样的组合。解法是**先排序**，让相同值相邻，然后在**同一层**用 `HashSet` 跳过已经选过的值——这样 `[1,2,5]` 只会由第一个 1 产生，第二个 1 在同一层被 `hashSet.contains` 挡住。

注意 `HashSet` 是**层内去重**，每一层递归都新建一个，跨层之间互不影响，所以 `[1,1,6]`（两个 1 来自不同层）依然能正常产生。

## 代码实现

```java
import java.util.*;

public class Leetcode_40 {
    private List<List<Integer>> resultList = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        if (candidates == null || candidates.length == 0) {
            return resultList;
        }

        Arrays.sort(candidates);
        backtrack(candidates, 0, 0, target, new ArrayList<>());
        return resultList;
    }

    private void backtrack(int[] candidates, int step, int curSum, int target, List<Integer> pathList) {
        if (curSum == target) {
            resultList.add(new ArrayList<>(pathList));
            return;
        }

        if (curSum > target) {
            return;
        }

        HashSet<Integer> hashSet = new HashSet<>();
        for (int index = step; index < candidates.length; index++) {
            if (hashSet.contains(candidates[index])) {
                continue;
            }

            hashSet.add(candidates[index]);
            pathList.add(candidates[index]);
            backtrack(candidates, index + 1, curSum + candidates[index], target, pathList);
            pathList.remove(pathList.size() - 1);
        }
    }
}
```

复杂度：时间 O(2^n)（每个元素选或不选，最坏指数级）；空间 O(n)（递归栈深度 + 每层的 HashSet）。

## 关键点

1. **排序是去重的前提**：只有排序后相同值才相邻，同一层的 `HashSet` 才能正确地把「第二个 1」识别为重复并跳过。不排序的话去重会失效。
2. **`HashSet` 是层内去重，不是全局去重**：每层递归 `new HashSet<>()`，只在当前 `for` 循环内生效。这样 `[1,1,6]` 里两个 1 分别出现在不同层，仍然能被枚举出来。
3. **递归传 `index + 1` 实现「每元素只用一次」**：与 #39 传 `index` 形成对照——#39 可重复选，本题不可重复选。
4. **`curSum` 用传参回溯**：`curSum + candidates[index]` 作为实参传入，因为 `int` 是值传递，递归返回后外层 `curSum` 自动保持原值，不需要手动减回去（和 #39 手动加减的写法等价，两种都对）。
