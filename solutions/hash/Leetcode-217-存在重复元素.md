# LeetCode 217 - Contains Duplicate（存在重复元素）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | https://leetcode.cn/problems/contains-duplicate/ |
| 类别 | 哈希表 |
| 关联题目 | #219 存在重复元素 II · #220 存在重复元素 III · #26 删除有序数组中的重复项 |

---

## 题目描述

给你一个整数数组 `nums` 。如果任一值在数组中出现**至少两次**，返回 `true`；如果数组中每个元素互不相同，返回 `false`。

### 示例

```
输入：nums = [1,2,3,1]
输出：true

输入：nums = [1,2,3,4]
输出：false

输入：nums = [1,1,1,3,3,4,3,2,4,2]
输出：true
```

### 约束

- `1 <= nums.length <= 10^5`
- `-10^9 <= nums[i] <= 10^9`

---

## 解题思路

### 核心思想：判重的本质是「查过没有」

题目只问「有没有重复」，**不关心重复几次、重复在哪**。所以要做的只有一件事：遍历时记住**哪些数出现过**，遇到一个已经在记忆里的数就立即返回 `true`。

「记住 + 查询」这个需求，`HashSet` 天然契合——`contains()` 平均 O(1)，比 `HashMap` 更贴切（不需要存 value 计数）。

因此解法就两步：

1. 维护一个 `HashSet` 存放「已经见过的数」
2. 遍历数组：当前数已在集合中 → 立即返回 `true`；否则加入集合

遍历结束仍未触发返回，说明全部互异 → 返回 `false`。

---

## 代码实现

### 代码

```java
public boolean containsDuplicate(int[] nums) {
    if (nums == null || nums.length == 0) {
        return false;
    }

    HashSet<Integer> dataSet = new HashSet<>();
    for (int num : nums) {
        if (dataSet.contains(num)) {
            return true;
        }
        dataSet.add(num);
    }

    return false;
}
```

### 复杂度

- **时间 O(n)**：每个元素一次 `contains` + 一次 `add`，平均 O(1)。最好情况前两个元素就重复，O(1) 结束
- **空间 O(n)**：最坏情况全部互异，集合要装下 n 个元素

---

## 关键点

1. **判重用 `Set` 而不是 `Map`**
   只需要回答「在不在」，不需要计数，`HashSet<Integer>` 比 `HashMap<Integer, Integer>` 语义更准、内存更省。

2. **短路返回是哈希法的隐藏优势**
   遇到第一对重复立刻结束，平均比较次数远小于 n——这一点是「先全部装进集合再比 size」那类写法做不到的，后者无论如何都要处理完整个数组。

3. **`add()` 的返回值就是判重结果**
   `Set.add(e)`：`e` 不存在时插入并返回 `true`，已存在时不插入并返回 `false`。所以 `contains` + `add` 的两次哈希查找可以合并成一次：

   ```java
   if (!dataSet.add(num)) {   // 添加失败 = 已存在 = 有重复
       return true;
   }
   ```

   合并后连开头的空数组判断都可以省掉——空数组直接跳过循环返回 `false`，结果一致。

4. **`Arrays.asList(int[])` 的泛型陷阱**
   想一次性构造集合时，很自然会写 `new HashSet<>(Arrays.asList(nums))`，但这是**错的**：

   ```java
   int[] nums = {1, 2, 3, 1};
   System.out.println(Arrays.asList(nums).size());  // 输出 1，不是 4！
   ```

   原因：`Arrays.asList(T... a)` 的泛型参数 `T` 要求引用类型，`int[]` 整体是一个对象，被当成 `T` 的**单个实例**，得到的是 `List<int[]>`（只含一个元素，即数组本身）。正确做法是先装箱：`Arrays.stream(nums).boxed().collect(Collectors.toSet())`。

5. **HashSet 的时间复杂度是「平均」O(1)**
   `Integer` 的 `hashCode()` 就是自身值，散列均匀，实际表现稳定；严格意义上最坏情况（极端哈希碰撞）会退化，但 `int` 场景不必担心。

---

## 关联题目

| 题号 | 题目 | 与本题的差异 |
|------|------|-------------|
| [#219](https://leetcode.cn/problems/contains-duplicate-ii/) | 存在重复元素 II | 增加约束：重复的两个下标差 ≤ k。解法升级为**滑动窗口 + HashSet**，窗口大小保持 k |
| [#220](https://leetcode.cn/problems/contains-duplicate-iii/) | 存在重复元素 III | 约束变为：值差 ≤ t 且下标差 ≤ k。解法升级为**桶排序**（桶大小 t+1） |
| [#26](https://leetcode.cn/problems/remove-duplicates-from-sorted-array/) | 删除有序数组中的重复项 | 数组**已排序**，用双指针原地去重，不需要哈希 |

> 这三题是典型的「**同一个判重需求，加约束 → 换数据结构**」的递进题组：无约束用 HashSet → 加下标距离用滑动窗口 → 加值域距离用桶排序。
