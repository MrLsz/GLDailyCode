# LeetCode 77 - Combinations（组合）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [组合](https://leetcode.cn/problems/combinations/) |
| 类别 | 回溯（Backtracking） |
| 关联题目 | #39 组合总和 · #40 组合总和 II · #46 全排列 |

---

## 题目描述

给定两个整数 `n` 和 `k`，返回范围 `[1, n]` 中所有可能的 `k` 个数的组合。可以按任意顺序返回答案。

示例：

```
示例 1：
输入：n = 4, k = 2
输出：[[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]

示例 2：
输入：n = 1, k = 1
输出：[[1]]
```

约束：

- `1 <= n <= 20`
- `1 <= k <= n`

## 解题思路

这是「组合」的模板题，比排列简单的地方在于**组合不关心顺序**——`[1,2]` 和 `[2,1]` 是同一个组合，只保留一个。

去重的关键就是 **`step` 起点的递推**：

1. **`for` 循环从 `step` 开始**：`step` 表示「本轮可以从哪个数开始选」。第一次从 1 开始，选完 1 之后下一层从 2 开始（`recursion(n, k, index + 1, pathList)`），这样只会朝「比当前更大的数」方向选，天然保证 `[1,2]` 被枚举而 `[2,1]` 不会出现。
2. **终止条件 `pathList.size() == k`**：路径里已经凑满 `k` 个数，说明找到一个完整组合，深拷贝进 `resultList`。
3. **递归传 `index + 1`**：每个数字只允许用一次（这是和 #39 组合总和「可重复选」的关键区别，那题传的是 `index`）。

因为不需要像排列那样用 `usedFlags` 标记「哪些用过」，`step` 起点本身就保证了「不回头、不重复」，所以整体代码非常干净。

## 代码实现

```java
import java.util.*;

public class Leetcode_77 {
    private List<List<Integer>> resultList = new ArrayList<>();

    public List<List<Integer>> combine(int n, int k) {
        recursion(n, k, 1, new ArrayList<>());
        return resultList;
    }

    private void recursion(int n, int k, int step, List<Integer> pathList) {
        if (pathList.size() == k) {
            resultList.add(new ArrayList<>(pathList));
            return;
        }

        for (int index = step; index <= n; index++) {
            pathList.add(index);
            recursion(n, k, index + 1, pathList);
            pathList.remove(pathList.size() - 1);
        }
    }
}
```

复杂度：时间 O(C(n,k) · k)（结果共 C(n,k) 个，每个复制 O(k)）；空间 O(k)（递归栈深度 + `pathList` 长度都是 k）。

## 关键点

1. **`step` 起点是组合去重的核心**：`for (int index = step; index <= n; index++)` 保证只向「更大的数」方向选，从根上杜绝了 `[1,2]` / `[2,1]` 这种顺序不同但内容相同的重复组合。
2. **递归传 `index + 1`**：每个数最多用一次。如果改成传 `index`，就变成「允许重复选」，那是 #39 组合总和的规则，不是本题。
3. **终止条件用 `pathList.size() == k`**：凑满 k 个数即收，不必等 `step` 走到 n 之后。
4. **`add` / `remove` 成对撤销**：这是回溯的标准动作，`add` 进分支、递归返回后 `remove` 最后一位，让路径状态在本层保持干净，好继续尝试下一个数。
