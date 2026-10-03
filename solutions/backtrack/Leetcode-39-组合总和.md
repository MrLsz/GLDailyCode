# LeetCode 39 - Combination Sum（组合总和）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [组合总和](https://leetcode.cn/problems/combination-sum/) |
| 类别 | 回溯（Backtracking） |
| 关联题目 | #40 组合总和 II · #77 组合 · #216 组合总和 III · #46 全排列 |

---

## 题目描述

给定一个**无重复元素**的整数数组 `candidates` 和一个目标整数 `target`，找出 `candidates` 中所有可以使数字和为 `target` 的组合。`candidates` 中的**同一个数字可以被无限制重复选取**。解集不能包含重复的组合（`[2,2,3]` 和 `[2,3,2]` 视为同一组合，只保留一个）。

示例：

```
示例 1：
输入：candidates = [2,3,6,7], target = 7
输出：[[2,2,3],[7]]

示例 2：
输入：candidates = [2,3,5], target = 8
输出：[[2,2,2,2],[2,3,3],[3,5]]

示例 3：
输入：candidates = [2], target = 1
输出：[]
```

约束：

- `1 <= candidates.length <= 30`
- `2 <= candidates[i] <= 40`
- `candidates` 中所有元素互不相同
- `1 <= target <= 40`

## 解题思路

这是「组合类回溯」的经典题，和排列不同，组合不关心顺序，所以 `[2,3]` 和 `[3,2]` 只能算一个。核心是两件事：

1. **用 `step` 索引起点避免重复组合**：回溯时 `for` 循环从 `step` 开始（而不是每次从 0 开始），这样只会朝「当前下标及之后」的方向选，天然保证组合不重复——`[2,3]` 会被枚举，但 `[3,2]` 不会，因为选 3 之后不会再回头选 2。
2. **递归传 `index` 而不是 `index + 1` 实现「可重复选」**：因为同一个数字可以无限用，所以下一层仍从当前 `index` 开始，允许 `[2,2,3]` 这种重复使用同一元素的情况。

再加一个剪枝：当 `curSum` 已经超过 `target` 时直接 `return`，不用继续往下递归（`candidates[i]` 都是正数，越加越大，没救）。

## 代码实现

```java
import java.util.*;

public class Leetcode_39 {
    private List<List<Integer>> resultList = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        if (candidates == null || candidates.length == 0) {
            return resultList;
        }

        backtrack(candidates, target, 0, 0, new ArrayList<>());
        return resultList;
    }

    private void backtrack(int[] candidates, int target, int step, int curSum, List<Integer> pathList) {
        if (curSum == target) {
            resultList.add(new ArrayList<>(pathList));
            return;
        }

        if (curSum > target) {
            return;
        }

        for (int index = step; index < candidates.length; index++) {
            curSum = curSum + candidates[index];
            pathList.add(candidates[index]);

            backtrack(candidates, target, index, curSum, pathList);
            pathList.remove(pathList.size() - 1);
            curSum = curSum - candidates[index];
        }
    }
}
```

复杂度：时间 O(n^(target/min))（回溯搜索树规模，n 为候选数，最坏分支数随 target 指数增长）；空间 O(target/min)（递归栈深度，最坏一路选最小元素叠到 target）。

## 关键点

1. **`step` 起点的作用**：`for (int index = step; ...)` 保证只向后选，是「组合去重」的关键。若每次从 0 开始，就会产生 `[2,3]` 和 `[3,2]` 两个重复组合。
2. **递归传 `index` 而非 `index + 1`**：这是本题和 #40 组合总和 II 的关键区别。传 `index` 允许当前元素被重复使用（`[2,2,3]`）；传 `index + 1` 则每个元素最多用一次。
3. **剪枝 `curSum > target` 提前返回**：`candidates` 全为正数，一旦超了就永远超，直接剪掉这一支，避免无效递归。`curSum == target` 的判定要放在剪枝之前，否则会漏掉恰好等于的情况。
4. **`curSum` 手动加减与 `pathList` 对称**：`add` 前 `curSum += x`，`remove` 后 `curSum -= x`，两处严格成对，保证回溯时状态干净。
