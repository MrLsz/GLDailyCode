# LeetCode 90 - Subsets II（子集 II）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [子集 II](https://leetcode.cn/problems/subsets-ii/) |
| 类别 | 回溯（Backtracking） |
| 关联题目 | #78 子集 · #47 全排列 II · #40 组合总和 II |

---

## 题目描述

给你一个可能包含重复元素的整数数组 `nums`，返回该数组所有可能的子集（幂集）。解集不能包含重复的子集，可以按任意顺序返回。

示例：

```
示例 1：
输入：nums = [1,2,2]
输出：[[],[1],[1,2],[1,2,2],[2],[2,2]]

示例 2：
输入：nums = [0]
输出：[[],[0]]
```

约束：

- `1 <= nums.length <= 10`
- `-10 <= nums[i] <= 10`

## 解题思路

和 #78 子集相比，唯一的区别是 `nums` 里有重复元素，需要**去重**。核心两步：

1. **先排序**：`Arrays.sort(nums)` 让重复元素相邻，这是「同值去重」的前提——只有相邻了，才能用「上一次选过就不选」的方式跳过；
2. **层内 `HashSet` 去重**：`backtrack` 每一层用一个局部 `dataSet` 记录「本层已经选过的值」。`for` 循环里如果 `dataSet` 已经包含当前 `nums[index]`，就 `continue` 跳过，避免在同一层对同一个值重复展开分支。

回溯骨架和 #78 一致：

- **每层先收集当前路径**：`resultList.add(new ArrayList<>(pathList))` 放在递归函数最前面，意味着每个节点（包括空集）都是一个合法子集，正好符合「子集 = 树上每个节点」的定义；
- **递归传 `index + 1`**：每个元素最多用一次，且只朝「更大的下标」方向选，保证子集内部有序、不回头；
- **`add` / `remove` 成对撤销**：标准回溯，进分支 `add`，返回后 `remove` 最后一位。

去重的关键理解：**排序 + 层内 HashSet** 只拦「同一层」的重复，不拦「跨层」的重复——比如 `[1,2,2]` 里，`[1,2]` 里第二个 `2` 是在 `[1]` 的下一层选出来的，属于不同层，所以 `[1,2]`、`[1,2,2]` 都能正确生成；而同一层想再选一个 `2`（即 `[1,2]` 之后本层再走 `2`）会被 `dataSet` 拦住，从而杜绝 `[1,2]` 出现两次。

## 代码实现

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Leetcode_90 {
    List<List<Integer>> resultList = new ArrayList<>();

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        backtrack(nums, 0, new ArrayList<>());
        return resultList;
    }

    public void backtrack(int[] nums, int stepIndex, List<Integer> pathList) {
        resultList.add(new ArrayList<>(pathList));

        Set<Integer> dataSet = new HashSet<>();
        for (int index = stepIndex; index < nums.length; index++) {
            if (dataSet.contains(nums[index])) {
                continue;
            }

            pathList.add(nums[index]);
            dataSet.add(nums[index]);
            backtrack(nums, index + 1, pathList);
            pathList.remove(pathList.size() - 1);
        }
    }
}
```

复杂度：时间 O(n·2^n)（结果共 2^n 个，每个子集复制 O(n)）；空间 O(n)（递归栈深度 + `pathList` 长度）。

## 关键点

1. **排序是去重前提**：不排序，重复元素不相邻，`dataSet` 依然能拦「同值」，但因为值散落，光靠「层内 set」去重容易漏；排序后重复值相邻，去重才稳定。
2. **`dataSet` 是每层新建的局部变量**：它的作用域是「当前这一层递归」，用来拦「同一层 for 循环里重复选同一个值」。放在函数内（而非全局）正是「层内去重」而非「全局去重」的关键。
3. **先收集再 for**：`resultList.add` 在最前面，保证空集和每一个中间节点都被收录，这是子集类题（区别于排列/组合）的标志性写法。
4. **`continue` 与 `add` 的顺序**：先判断 `dataSet.contains` 再 `dataSet.add`，确保「本层第一次遇到该值」时能正常展开，之后同层的重复值全部 `continue` 跳过。
