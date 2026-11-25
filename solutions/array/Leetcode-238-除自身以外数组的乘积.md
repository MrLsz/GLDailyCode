# LeetCode 238 - Product of Array Except Self（除自身以外数组的乘积）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [除自身以外数组的乘积](https://leetcode.cn/problems/product-of-array-except-self/) |
| 类别 | 数组 · 前缀积 |
| 关联题目 | #42 接雨水 · #135 分发糖果 · #268 丢失的数字 |

---

## 题目描述

给你一个整数数组 `nums`，返回数组 `answer`，其中 `answer[i]` 等于 `nums` 中除 `nums[i]` 之外其余各元素的乘积。

题目数据保证 `nums` 之中任意元素的全部前缀元素和后缀的乘积都在 32 位整数范围内。

请**不要使用除法**，且在 `O(n)` 时间复杂度内完成此题。

### 示例

```
输入：nums = [1,2,3,4]
输出：[24,12,8,6]
```

```
输入：nums = [-1,1,0,-3,3]
输出：[0,0,9,0,0]
```

### 约束

- `2 <= nums.length <= 10^5`
- `-30 <= nums[i] <= 30`

### 进阶

你可以在 `O(1)` 的额外空间复杂度内完成这个题目吗？（输出数组不被视为额外空间。）

---

## 解题思路

### 核心思想：把「除自己」拆成「左半边乘积 × 右半边乘积」

「除 `nums[i]` 之外所有元素的乘积」可以拆成两段：

- **左半边**：`nums[0..i-1]` 的乘积（`nums[i]` 左边所有元素）；
- **右半边**：`nums[i+1..n-1]` 的乘积（`nums[i]` 右边所有元素）。

于是用**两次遍历**分别求出这两半：

1. **从左到右**：`resultArray[i]` 存「左半边乘积」，即前缀积；
2. **从右到左**：用一个变量 `rightValue` 滚动记录「右半边乘积」，乘到 `resultArray[i]` 上。

这样既不用除法（避免数组中含 `0` 时的除零问题），又只扫两遍，`O(n)` 时间、`O(1)` 额外空间。

```
nums = [1, 2, 3, 4]

第一遍（前缀积，左边元素的乘积）：
  resultArray[0] = 1          （最左没有左元素）
  resultArray[1] = 1*1   = 1
  resultArray[2] = 1*2   = 2
  resultArray[3] = 2*3   = 6
  → [1, 1, 2, 6]

第二遍（从右到左乘后缀积）：
  rightValue = 1              （最右没有右元素）
  i=3: resultArray[3] = 6*1 = 6,   rightValue = 1*4 = 4
  i=2: resultArray[2] = 2*4 = 8,   rightValue = 4*3 = 12
  i=1: resultArray[1] = 1*12 = 12, rightValue = 12*2 = 24
  i=0: resultArray[0] = 1*24 = 24
  → [24, 12, 8, 6]
```

---

## 代码实现

```java
package gldailycode.array;

public class Leetcode_238 {
    public int[] productExceptSelf(int[] nums) {
        int[] resultArray = new int[nums.length];

        resultArray[0] = 1;
        for (int index = 1; index < nums.length; index++) {
            resultArray[index] = resultArray[index - 1] * nums[index - 1];
        }

        int rightValue = 1;
        for (int index = nums.length - 1; index >= 0; index--) {
            resultArray[index] = resultArray[index] * rightValue;
            rightValue = rightValue * nums[index];
        }

        return resultArray;
    }
}
```

### 复杂度

- **时间 O(n)**：两次独立的线性遍历，各扫一遍数组。
- **空间 O(1)**：除返回值 `resultArray` 外，只用一个 `rightValue` 变量（输出数组不计入额外空间）。

---

## 关键点

1. **拆成左右两半，绕开除法**：若允许除法，直接「总乘积 ÷ nums[i]」即可，但数组中一旦有 `0` 就会除零，且题目明确禁止除法。左右乘积法天然规避了 `0` 的问题——即使有 `0`，也只会让对应位置的前缀/后缀积为 `0`，逻辑依然正确。

2. **`resultArray[0] = 1` 是前缀积的基准**：下标 `0` 左边没有元素，其左半边乘积记为 `1`。同理第二遍的 `rightValue` 初始也为 `1`（最右元素右边没有元素）。两个 `1` 是乘法的单位元，是递推起点。

3. **第二遍从右往左，`rightValue` 实时滚动**：`rightValue` 每步先乘进 `resultArray[index]`（补上右半边），再 `*= nums[index]`（把当前元素并入右半边，供更左侧使用）。顺序不能颠倒，否则会把 `nums[index]` 自己也乘进去。

4. **第一遍的递推式 `resultArray[i] = resultArray[i-1] * nums[i-1]`**：左半边乘积 = 「上一位的左半边乘积」再乘「上一位元素本身」，与下标差一，边界别写错。

5. **输出数组不算额外空间**：这是本题达成 `O(1)` 空间的关键——`resultArray` 既是结果也是中间存储，复用同一块数组承载「前缀积 → 最终结果」两个阶段，无需再开第二个数组。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#42](https://leetcode.cn/problems/trapping-rain-water/) | 接雨水 | 同为「左右两次遍历」求每个位置的信息，但求的是左右最大高度再取交集 |
| [#135](https://leetcode.cn/problems/candy/) | 分发糖果 | 同为左右两次遍历分别确定每个位置的约束，再合并结果 |
| [#268](https://leetcode.cn/problems/missing-number/) | 丢失的数字 | 同属「数组整体关系」类，但用求和差值一步定位，而非乘积拆解 |
