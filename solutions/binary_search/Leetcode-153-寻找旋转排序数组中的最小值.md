# Leetcode-153-寻找旋转排序数组中的最小值

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [寻找旋转排序数组中的最小值](https://leetcode.cn/problems/find-minimum-in-rotated-sorted-array/) |
| 类别 | 二分查找 |
| 关联题目 | #33 搜索旋转排序数组、#154 寻找旋转排序数组中的最小值 II |

---

## 题目描述

已知一个长度为 `n` 的数组，预先按照升序排列，经由 1 到 `n` 次旋转后得到输入数组。数组中的元素互不相同。

请找出并返回数组中的最小元素，要求时间复杂度 O(log n)。

示例：

```
输入: nums = [3,4,5,1,2]
输出: 1
解释: 原数组为 [1,2,3,4,5]，旋转 3 次得到输入数组。
```

```
输入: nums = [4,5,6,7,0,1,2]
输出: 0
```

```
输入: nums = [11,13,15,17]
输出: 11
解释: 旋转 4 次等于没旋转，仍为升序数组。
```

约束：

- `n == nums.length`
- `1 <= n <= 5000`
- `-5000 <= nums[i] <= 5000`
- 所有整数互不相同，`nums` 原来是一个升序排序的数组

## 解题思路

旋转后的数组有个关键结构：它被「旋转点」（即最小值）切成**两段各自递增**的部分——前面是「大值段」，后面是「小值段」，最小值就是小值段的第一个元素。

拿 `[4,5,6,7,0,1,2]` 来说，`[4,5,6,7]` 是大值段，`[0,1,2]` 是小值段，最小值 `0` 是小值段的起点。

因为两段都递增，可以用二分。核心是用 `right` 指向的末尾元素当基准，判断 `mid` 落在哪一段：

- 若 `nums[mid] < nums[right]`：说明 `mid` 到 `right` 这一段是**递增**的（没跨旋转点），`mid` 落在小值段。最小值一定在 `mid` 左边（**含 mid 本身**，因为 `mid` 可能就是最小值），所以收缩 `right = mid`。
- 若 `nums[mid] > nums[right]`：说明 `mid` 落在大值段，最小值一定在 `mid` 右边，收缩 `left = mid + 1`。

循环条件是 `left < right`，不变量是「最小值始终落在闭区间 `[left, right]` 内」。当 `left == right` 时区间收敛到唯一元素，它就是答案。

拿 `[4,5,6,7,0,1,2]` 走一遍：

```
[0,6]，mid=3，nums[3]=7 > nums[6]=2 → 大值段，left=4
[4,6]，mid=5，nums[5]=1 < nums[6]=2 → 小值段，right=5
[4,5]，mid=4，nums[4]=0 < nums[5]=1 → 小值段，right=4
left==right==4，退出，返回 nums[4]=0   ✅
```

## 代码实现

```java
class Solution {
    public int findMin(int[] nums) {
        int leftIndex = 0;
        int rightIndex = nums.length - 1;

        while (leftIndex < rightIndex) {
            int midIndex = leftIndex + (rightIndex - leftIndex) / 2;
            if (nums[midIndex] < nums[rightIndex]) {
                rightIndex = midIndex;
            } else {
                leftIndex = midIndex + 1;
            }
        }

        return nums[leftIndex];
    }
}
```

复杂度：时间 O(log n)，每轮区间减半；空间 O(1)。

## 关键点

1. **`while` 用 `<` 不用 `<=`（最容易错的地方）**：这是「找最小值」的收缩模板，不变量是「答案在 `[left, right]` 内」，`left == right` 时只剩一个元素、它就是答案，循环必须结束。若写成 `<=`，`left == right` 时还会进循环，此时 `mid == left == right`，`nums[mid] < nums[right]` 为自己比自己、为 false，走 `else` 让 `left = mid + 1`，退出后 `return nums[left]` 就越界了。

2. **`right = mid` 不能写成 `right = mid - 1`**：当 `mid` 落在小值段时，`mid` 本身可能就是最小值，减一就会把它跳过。上面例子里 `mid=4` 指向 `0` 正是最小值，若 `right = mid - 1 = 3` 就直接漏掉答案。而 `left = mid + 1` 之所以能加一，是因为「mid 在大值段」时 `mid` 不可能是最小值（它比后面某元素大）。

3. **跟 `right` 比而不是跟 `left` 比**：拿 `mid` 跟 `left` 比，在「数组没旋转」（如 `[11,13,15,17]`）时 `nums[mid] > nums[left]` 恒成立，会一直往右找、永远找不到最小值。跟 `right` 比则 `nums[mid] > nums[right]` 只在 `mid` 真正跨过旋转点（落在大值段）时才成立，天然兼容「没旋转」的边界。

4. **`==` 不会出现**：本题保证元素互不相同，且只要 `left < right`，向下取整的 `mid` 一定严格 `< right`，所以 `nums[mid] == nums[right]` 永远不成立。这个前提是解法成立的关键——换成 #154（允许重复）时，`nums[mid] == nums[right]` 就必须单独处理（`right--` 去重）。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #33 | 搜索旋转排序数组 | 同样利用「两段递增」结构二分，但要额外判断目标值落在哪一段再收缩 |
| #154 | 寻找旋转排序数组中的最小值 II | 允许重复元素，出现 `nums[mid] == nums[right]` 时用 `right--` 去重，复杂度退化到 O(n) |
