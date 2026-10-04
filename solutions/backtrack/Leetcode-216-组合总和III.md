# LeetCode 216 - Combination Sum III（组合总和 III）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [组合总和 III](https://leetcode.cn/problems/combination-sum-iii/) |
| 类别 | 回溯（Backtracking） |
| 关联题目 | #39 组合总和 · #40 组合总和 II · #77 组合 |

---

## 题目描述

找出所有相加之和为 `n` 的 `k` 个数的组合，且满足：只使用数字 `1` 到 `9`，每个数字最多使用一次。返回所有可能的组合，不能包含相同的组合两次。

示例：

```
示例 1：
输入：k = 3, n = 7
输出：[[1,2,4]]

示例 2：
输入：k = 3, n = 9
输出：[[1,2,6],[1,3,5],[2,3,4]]
```

约束：

- `2 <= k <= 9`
- `1 <= n <= 60`

## 解题思路

这题是 #77 组合 + #39 组合总和的结合体：既限定了「选 `k` 个数」，又限定了「和为 `n`」，候选数字固定为 `1` 到 `9` 且每个最多用一次。

回溯的两条主线：

1. **`step` 起点去重**：`for (int index = step; index <= 9; index++)` 只朝「更大的数」方向选，从根上保证不会出现 `[1,2]` 和 `[2,1]` 这种顺序不同但内容相同的组合；
2. **`curNum` 累加当前和**：`curNum += index` 进分支、递归后 `curNum -= index` 撤销，避免每次重算和。

终止条件 `pathList.size() == k && curNum == n`：凑满 `k` 个数且和正好等于 `n` 才收集结果。这里有两个约束必须**同时**满足——只有长度对但和不对（或和对了但长度不对）都不是答案，会继续递归探索或自然剪枝结束。

每个数字最多用一次，体现在递归传 **`index + 1`**（和 #39 组合总和传 `index` 允许重复选形成对照）。

## 代码实现

```java
import java.util.ArrayList;
import java.util.List;

public class Leetcode_216 {
    private static final int MAX_NUMBER = 9;

    private List<List<Integer>> resultList = new ArrayList<>();

    public List<List<Integer>> combinationSum3(int k, int n) {
        backtrack(k, n, 1, 0, new ArrayList<>());
        return resultList;
    }

    private void backtrack(int k, int n, int step, int curNum, List<Integer> pathList) {
        if (pathList.size() == k && curNum == n) {
            resultList.add(new ArrayList<>(pathList));
            return;
        }

        for (int index = step; index <= MAX_NUMBER; index++) {
            curNum += index;
            pathList.add(index);
            backtrack(k, n, index + 1, curNum, pathList);

            curNum -= index;
            pathList.remove(pathList.size() - 1);
        }
    }
}
```

复杂度：时间 O(C(9,k))（结果总数就是「从 9 个数里选 k 个」的组合数）；空间 O(k)（递归栈深度 + `pathList` 长度）。

## 关键点

1. **终止条件两个条件取「且」**：`pathList.size() == k && curNum == n`，缺一不可。只满足长度不满足和会继续往下选（若 `curNum` 已超过 `n`，后续只会更大，属于自然剪枝）；只满足和不满足长度也不会被收集。
2. **`curNum` 的累加与撤销**：进分支 `curNum += index`，递归返回后 `curNum -= index`，让当前层的 `curNum` 在尝试下一个数时保持正确，不重复累加。
3. **`step` 起点 + `index + 1` 双重去重**：`step` 保证不回头，`index + 1` 保证每个数字只用一次，两者配合避免重复组合。
4. **`MAX_NUMBER = 9` 是候选上界**：题目限定只用 1~9，所以循环上界固定为 9，不是 `n`。
