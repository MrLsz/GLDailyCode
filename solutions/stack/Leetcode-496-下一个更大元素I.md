# Leetcode-496-下一个更大元素 I

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [下一个更大元素 I](https://leetcode.cn/problems/next-greater-element-i/) |
| 类别 | 单调栈 |
| 关联题目 | #739 每日温度、#503 下一个更大元素 II、#42 接雨水 |

---

## 题目描述

`nums1` 中数字 `x` 的**下一个更大元素**是指 `x` 在 `nums2` 中对应位置右侧的第一个比 `x` 大的元素。

给你两个**没有重复元素**的数组 `nums1` 和 `nums2`，下标从 `0` 开始计数，其中 `nums1` 是 `nums2` 的子集。

对于每个 `0 <= i < nums1.length`，找出满足 `nums1[i] == nums2[j]` 的下标 `j`，并且在 `nums2` 确定 `nums2[j]` 的**下一个更大元素**。如果不存在下一个更大元素，那么本次查询的答案是 `-1`。

返回一个长度为 `nums1.length` 的数组 `answer` 作为答案，其中 `answer[i]` 是如上所述的**下一个更大元素**。

示例：

```
输入：nums1 = [4,1,2], nums2 = [1,3,4,2]
输出：[-1,3,-1]
解释：4 在 nums2 中右侧没有更大元素，答案是 -1；1 的下一个更大元素是 3；2 右侧没有更大元素，答案是 -1
```

```
输入：nums1 = [2,4], nums2 = [1,2,3,4]
输出：[3,-1]
```

约束：

- `1 <= nums1.length <= nums2.length <= 1000`
- `0 <= nums1[i], nums2[i] <= 10^4`
- `nums1` 和 `nums2` 中所有整数互不相同
- `nums1` 中的所有整数同样出现在 `nums2` 中

## 解题思路

这是 #739「每日温度」的单调栈模板直接套用，多了一步「把结果映射回 nums1」。

整体分两段：

1. **对 nums2 用单调栈求「下一个更大元素」**：从右往左遍历 nums2，维护一个**单调递减栈**（栈里存的是值）。对每个元素，先弹出栈里所有「比它小或相等」的元素——这些元素被当前元素挡住，不可能再成为任何更左侧元素的「下一个更大元素」；弹完后，栈顶（如果非空）就是当前元素的「下一个更大元素」，栈空则记为 `-1`；最后把当前元素压栈。
2. **用 HashMap 存结果，再映射回 nums1**：因为 nums2 元素唯一，直接用一个 `Map<元素值, 下一个更大元素>` 记录，然后遍历 nums1，按值查表填入结果数组即可。

这里和 #739 的差别只有两点：一是栈里存「值」而不是「下标」，因为本题不需要算距离、直接要那个更大的值；二是结果不是按 nums2 原序返回，而要按 nums1 的查询顺序重排，所以中间用 HashMap 中转。

从右往左遍历 + 弹掉比自己小的，本质就是让栈始终维持「右边一串单调递减的候选」，栈顶就是离当前元素最近的更大者。

复杂度：时间 O(n)（nums2 每个元素入栈出栈各一次，nums1 查表 O(1)）；空间 O(n)（HashMap 和栈最坏 O(n)）。

## 代码实现

```java
package gldailycode.stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class Leetcode_496 {
// 输入：nums1 = [4,1,2], nums2 = [1,3,4,2].
// 输出：[-1,3,-1]
// 解释：nums1 中每个值的下一个更大元素如下所述：
// - 4 ，用加粗斜体标识，nums2 = [1,3,4,2]。不存在下一个更大元素，所以答案是 -1 。
// - 1 ，用加粗斜体标识，nums2 = [1,3,4,2]。下一个更大元素是 3 。
// - 2 ，用加粗斜体标识，nums2 = [1,3,4,2]。不存在下一个更大元素，所以答案是 -1 。

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> dataMap = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();


        for (int index = nums2.length - 1; index >= 0; index--) {
            while (!stack.isEmpty() && stack.peek() <= nums2[index]) {
                stack.pop();
            }

            if (!stack.isEmpty()) {
                dataMap.put(nums2[index], stack.peek());
            } else {
                dataMap.put(nums2[index], -1);
            }
            stack.push(nums2[index]);
        }

        int[] resultArray = new int[nums1.length];
        for (int index = 0; index < nums1.length; index++) {
            resultArray[index] = dataMap.get(nums1[index]);
        }

        return resultArray;
    }
}
```

## 关键点

1. **从右往左遍历 + 单调递减栈**：栈里始终是「右边一串单调递减的候选」，弹掉比自己小的之后，栈顶就是最近的更大元素。这是「下一个更大」系列的标准模板。
2. **弹栈条件用 `<=` 而不是 `<`**：因为 nums2 元素互不相同，`<=` 和 `<` 在本题等价；但写成 `<=` 更稳，即便有重复值也能正确处理「相等不构成更大」。
3. **栈里存值而非下标**：和 #739 存下标不同，本题要的答案就是那个更大的「值」本身，不涉及距离计算，存值即可。
4. **HashMap 中转映射**：单调栈算的是 nums2 内部的结果，而答案要按 nums1 的顺序返回，用 `元素值 → 下一个更大` 的映射查表重排，一步到位。
5. **`nums1` 是 `nums2` 的子集且元素唯一**：正是这个约束让「按值查表」可行，查不到的情况不会出现，`get` 返回的一定是有效值。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #739 | 每日温度 | 单调栈模板题，存下标算距离；本题存值取「下一个更大的值」 |
| #503 | 下一个更大元素 II | 循环数组版本，需要遍历两遍或用 `i % n` 模拟环形 |
| #42 | 接雨水 | 单调栈按层计算积水，栈中存递减高度 |
