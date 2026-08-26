# LeetCode 169 - Majority Element（多数元素）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | https://leetcode.cn/problems/majority-element/ |
| 类别 | 哈希表 · 摩尔投票 |
| 关联题目 | #229 多数元素 II |

---

## 题目描述

给定一个大小为 `n` 的数组 `nums`，返回其中的**多数元素**。多数元素是指在数组中出现次数**大于 ⌊n/2⌋** 的元素。

你可以假设数组是非空的，并且给定的数组总是存在多数元素。

### 示例

```
输入：nums = [3,2,3]
输出：3

输入：nums = [2,2,1,1,1,2,2]
输出：2
```

### 约束

- `n == nums.length`
- `1 <= n <= 5 * 10^4`
- `-10^9 <= nums[i] <= 10^9`

**进阶**：尝试设计时间复杂度 O(n)、空间复杂度 O(1) 的算法解决此问题。

---

## 解题思路

### 核心思想：多数元素出现次数 > n/2

「多数元素」的定义是**出现次数严格大于 n/2**，这个条件比「出现次数最多」更强——它意味着多数元素的数量超过了其余所有元素的总和。基于这个强条件，有几种解法：

1. **HashMap 计数**：统计每个元素的出现次数，第一个超过 n/2 的即为答案（O(n) 时间 / O(n) 空间）
2. **摩尔投票（Boyer-Moore）**：利用「多数元素数量占优」两两抵消，O(n) 时间 / O(1) 空间，是本题的最优解
3. **排序取中位数**：排序后下标 `n/2` 处必然是多数元素（O(n·log n) 时间）

### 方法一：HashMap 计数

边遍历边计数，一旦某个元素的次数超过 `n/2`，立即返回——因为多数元素只有可能是一个，第一个满足条件的就是答案。

```
遍历 nums[i]:
  count = map.getOrDefault(nums[i], 0) + 1
  map.put(nums[i], count)
  if count > n / 2:
      return nums[i]
```

> **为什么可以「边计数边返回」**：题目保证多数元素一定存在且唯一，所以第一个让 `count` 超过 `n/2` 的元素就是答案，无需遍历完再二次扫描找最大值。

#### 复杂度分析（方法一）

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n) — 遍历一次，HashMap 操作 O(1) |
| 空间 | O(n) — 最坏存 n 个不同元素 |

### 方法二：摩尔投票（Boyer-Moore）

空间 O(1) 的关键思路：多数元素出现次数 **> n/2**，意味着它的数量比**其余所有元素加起来**还多。既然如此，把「多数元素」和「非多数元素」两两配对抵消，最后**剩下的一定是多数元素**。

```
维护候选 candidate 和计数 count:
  if count == 0: candidate = 当前元素   // 抵消完了，重新立候选
  count += (当前元素 == candidate) ? 1 : -1
```

- 遇到和候选相同的 → `count++`（同阵营壮大）
- 遇到不同的 → `count--`（两两抵消）
- `count` 归零 → 说明候选被抵消光，换下一个元素当候选

#### 复杂度分析（方法二）

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n) — 单次遍历 |
| 空间 | O(1) — 只用了 candidate、count 两个变量 |

### 三种方法对比

| 方法 | 时间 | 空间 | 说明 |
|------|------|------|------|
| HashMap 计数 | O(n) | O(n) | 直观，但需要额外空间 |
| 摩尔投票 | O(n) | O(1) | 最优解，利用多数元素数量占优 |
| 排序取中位数 | O(n·log n) | O(log n) | 思路巧妙，但受排序复杂度限制 |

---

## 代码实现

### 方法一：HashMap 计数

```java
import java.util.HashMap;

public class Leetcode_169 {
    public int majorityElement(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }

        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for (int index = 0; index < nums.length; index++) {
            Integer count = hashMap.getOrDefault(nums[index], 0) + 1;
            hashMap.put(nums[index], count);
            if (count > nums.length / 2) {
                return nums[index];
            }
        }

        return -1;
    }
}
```

**写法要点**：
- `getOrDefault` 一行搞定「首次出现初始化 + 累加」，比显式判空更简洁
- 题目保证多数元素存在，最后的 `return -1` 只是防御性兜底（实际不会走到）

### 方法二：摩尔投票（Boyer-Moore）

```java
class Solution {
    public int majorityElement(int[] nums) {
        int candidate = nums[0];
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;      // 抵消归零，重新立候选
            }
            count += (num == candidate) ? 1 : -1;
        }

        return candidate;
    }
}
```

**为什么正确**：多数元素出现次数 > n/2，比其余所有元素总数还多。抵消过程中，每「消耗」一个多数元素至少要搭配一个非多数元素，但非多数元素数量不够，所以**多数元素永远无法被完全抵消**，最终 `candidate` 一定是它。

> 注意：摩尔投票的结论依赖「多数元素一定存在」这一前提。若题目不保证存在（如 #229），投票结束后还需**二次遍历验证**候选的真实次数是否 > n/2。

### 方法三：排序取中位数

多数元素占比超过一半，排序后必然**跨越中点**，所以下标 `n/2` 处一定是多数元素：

```java
import java.util.Arrays;

class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length / 2];
    }
}
```

---

## 关键点总结

1. **多数元素 ≠ 众数**：多数元素要求次数 > n/2（更严格），因此答案**唯一**；普通众数可能不唯一
2. **「数量占优」是可利用的性质**：多数元素比其余元素总和还多，是摩尔投票「两两抵消」正确性的根基
3. **摩尔投票是本题最优解**：O(n)/O(1)，面试高频考点，务必掌握；但它**依赖「多数元素一定存在」**，不保证存在时要加二次验证
4. **HashMap 计数适合快速落地**：O(n)/O(n)，思路直接；`getOrDefault` + 边计数边返回是常见简洁写法
5. **排序取中位数**：利用了「过半必然跨中点」的巧妙性质，但受 O(n·log n) 限制，不如投票法

---

## 延伸思考

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #229 | 多数元素 II | 找出现次数 > n/3 的元素（至多两个），摩尔投票需维护两个候选并二次验证 |
