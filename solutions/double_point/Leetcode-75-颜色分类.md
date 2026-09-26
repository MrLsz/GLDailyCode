# LeetCode 75 - Sort Colors（颜色分类）

> 颜色分类是「三路划分」的经典题，也被称为荷兰国旗问题——用三个指针把数组一次遍历分成 `[0 区 | 1 区 | 2 区]` 三段。这个划分思想是快速排序优化（处理大量重复元素）和 #215 快速选择的基础，值得吃透。

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | https://leetcode.cn/problems/sort-colors/ |
| 类别 | 双指针 |
| 关联题目 | #283 Move Zeroes, #88 Merge Sorted Array, #215 Kth Largest Element in an Array |

---

## 题目描述

给定一个包含红色、白色和蓝色、共 `n` 个元素的数组 `nums`，原地对它们进行排序，使得相同颜色的元素相邻，并按照红色（0）、白色（1）、蓝色（2）的顺序排列。要求**不使用库的 sort 函数**，只用一个整数 0、1、2 分别表示红色、白色、蓝色。

```
示例 1:
输入: nums = [2,0,2,1,1,0]
输出: [0,0,1,1,2,2]

示例 2:
输入: nums = [2,0,1]
输出: [0,1,2]
```

要求：原地排序，最好一趟扫描完成。

---

## 解题思路

三个指针维护三个区间的边界：

- `leftIndex`：0 区的右边界，`[0, leftIndex)` 已经全是 0；
- `rightIndex`：2 区的左边界，`(rightIndex, len-1]` 已经全是 2；
- `currentIndex`：当前扫描位置，`[leftIndex, currentIndex)` 之间已经全是 1。

扫描 `nums[currentIndex]`：

- 是 **0**：和 `leftIndex` 交换，`leftIndex++`、`currentIndex++`；
- 是 **2**：和 `rightIndex` 交换，`rightIndex--`（换过来的元素还没检查，`currentIndex` 不动）；
- 是 **1**：落在中间，`currentIndex++` 即可。

关键不变量：`[0, leftIndex)` 全 0、`[leftIndex, currentIndex)` 全 1、`(rightIndex, len-1]` 全 2，`[currentIndex, rightIndex]` 是待处理区。

```text
nums = [2, 0, 2, 1, 1, 0]

currentIndex=0, nums[0]=2 → 与 rightIndex=5 交换 → [0,0,2,1,1,2], rightIndex=4
currentIndex=0, nums[0]=0 → 与 leftIndex=0 交换 → [0,0,2,1,1,2], leftIndex=1, currentIndex=1
currentIndex=1, nums[1]=0 → 与 leftIndex=1 交换 → [0,0,2,1,1,2], leftIndex=2, currentIndex=2
currentIndex=2, nums[2]=2 → 与 rightIndex=4 交换 → [0,0,1,1,2,2], rightIndex=3
currentIndex=2, nums[2]=1 → currentIndex=3
currentIndex=3, nums[3]=1 → currentIndex=4
currentIndex=4 > rightIndex=3 → 结束

结果: [0,0,1,1,2,2]
```

### 复杂度分析

- **时间**：`O(N)`——每个元素至多被交换一次，`currentIndex` 和 `rightIndex` 相遇即停，一趟完成
- **空间**：`O(1)`——只用一个临时变量，原地交换

---

## 代码实现

```java
public void sortColors(int[] nums) {
    int leftIndex = 0;
    int rightIndex = nums.length - 1;
    int currentIndex = 0;

    while (currentIndex <= rightIndex) {
        if (nums[currentIndex] == 0) {
            swap(nums, leftIndex, currentIndex);
            leftIndex++;
            currentIndex++;   // 换到左边的一定是 1，可安全前进
        } else if (nums[currentIndex] == 2) {
            swap(nums, currentIndex, rightIndex);
            rightIndex--;     // 换过来的元素未检查，不前进
        } else {
            currentIndex++;   // 1 直接前进
        }
    }
}

private void swap(int[] nums, int i, int j) {
    int tempValue = nums[i];
    nums[i] = nums[j];
    nums[j] = tempValue;
}
```

> **优化要点**：
> - **补上 `currentIndex++`（关键修复）**：原代码在 `nums[currentIndex] == 0` 分支交换后只 `leftIndex++`、忘了 `currentIndex++`，会卡在当前位反复和 0 交换导致死循环。因为 `leftIndex` 位置只可能是 0 或 1（2 早被换到右边），交换后 `nums[currentIndex]` 一定是 1，可以安全前进
> - `swap` 抽成私有方法，两个分支复用，避免两处内联交换重复
> - 删掉 `nums == null || length <= 1` 的冗余特判——空数组 `rightIndex=-1` 时 `while` 条件不成立、单元素只循环一次，天然兜住

---

## 关键点总结

1. **三个指针各司其职**：`leftIndex` 管 0 区右边界、`rightIndex` 管 2 区左边界、`currentIndex` 管扫描位置，`[leftIndex, currentIndex)` 恒为 1 区
2. **0 分支交换后要 `currentIndex++`**：这是最易漏的点——`leftIndex` 处只可能是 0 或 1，交换后当前位置必是 1，前进不会出错
3. **2 分支交换后 `currentIndex` 不动**：`rightIndex` 换过来的是未检查元素，必须停留再判断一次
4. **循环条件是 `<=` 而非 `<`**：当 `currentIndex == rightIndex` 时该位置还没处理，必须进循环，否则会漏判一个元素
5. **一趟扫描 O(N)**：三个指针单调移动（`currentIndex` 和 `leftIndex` 只增、`rightIndex` 只减），每个元素只访问常数次

---

## 延伸思考

| 题目 | 关联点 |
|------|--------|
| #283 Move Zeroes | 双指针把 0 移到末尾——本质是「0/非0」两路划分，是三路划分的退化版 |
| #88 Merge Sorted Array | 两个有序数组合并，从尾部往前的双指针——同「不变量 + 指针」思想 |
| #215 Kth Largest Element in an Array | 快速选择的分区函数——三路划分能高效处理大量重复元素的分区 |
