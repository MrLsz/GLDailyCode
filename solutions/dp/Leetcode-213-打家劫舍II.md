# LeetCode 213 - House Robber II（打家劫舍 II）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | https://leetcode.cn/problems/house-robber-ii/ |
| 类别 | 动态规划 |
| 关联题目 | #198 打家劫舍（线性版）, #337 打家劫舍 III（树形版） |

---

## 题目描述

你是一个专业的小偷，计划偷窃沿街的房屋。每间房内都藏有一定的现金，影响你偷窃的唯一制约因素是**相邻的房屋装有相互连通的防盗系统**，如果两间相邻的房屋在同一晚上被小偷闯入，系统会自动报警。

给定一个代表每个房屋存放金额的非负整数数组 `nums`，计算你在不触动警报装置的情况下，一夜之内能够偷窃到的最高金额。

本题与 #198 的唯一区别：**房屋首尾相连**，即第一间和最后一间也是相邻的，同样不能同时偷。

### 示例

```
输入：nums = [2,3,2]
输出：3
解释：不能偷 1 号（金额 2）和 3 号（金额 2）——它们首尾相邻，
     只能偷中间 2 号（金额 3）。
```

```
输入：nums = [1,2,3,1]
输出：4
解释：偷 1 号（1）和 3 号（3），金额 1 + 3 = 4。
```

```
输入：nums = [1,2,3]
输出：3
```

### 约束

- `1 <= nums.length <= 100`
- `0 <= nums[i] <= 1000`

---

## 解题思路

### 核心思想：拆环，转成两个线性子问题

环形问题最常用的处理手段就是**把环拆开**。因为第一间和最后一间不能同时偷，所以任意一种合法方案，要么「偷了第一间」，要么「没偷第一间」，二者必居其一且互斥：

- **偷了第一间** → 最后一间（与第一间相邻）一定不能偷 → 问题退化为在 `nums[0 .. len-2]` 上的线性打家劫舍
- **没偷第一间** → 最后一间不受约束 → 问题退化为在 `nums[1 .. len-1]` 上的线性打家劫舍

两个子区间分别算一遍，取较大值就是最终答案。线性部分直接复用 #198 的 DP。

```text
答案 = max( robLinear(nums[0 .. len-2]), robLinear(nums[1 .. len-1]) )
```

### 线性部分的 DP（同 #198）

```text
定义 dp[i] = 考虑下标 0 ~ i 的房屋（含 i），能偷到的最大金额

状态转移：
  dp[i] = max(dp[i-1], dp[i-2] + nums[i])
        └─ 不偷 i：等于前 i-1 间的最优解
           └─ 偷 i：第 i-1 间不能偷，只能从 dp[i-2] 转移

初始化：
  dp[0] = nums[0]              —— 只有一间只能偷它
  dp[1] = max(nums[0], nums[1]) —— 两间取大的

目标：dp[len-1]
```

### DP 表格推演（示例 2：nums = [1,2,3,1]）

```text
两个子区间分别是 [1,2,3] 和 [2,3,1]

子区间 [1,2,3]：
  dp[0] = 1
  dp[1] = max(1, 2) = 2
  dp[2] = max(dp[1], dp[0] + 3) = max(2, 1 + 3) = 4
  -> robLinear = 4

子区间 [2,3,1]：
  dp[0] = 2
  dp[1] = max(2, 3) = 3
  dp[2] = max(dp[1], dp[0] + 1) = max(3, 2 + 1) = 3
  -> robLinear = 3

答案 = max(4, 3) = 4
```

---

## 代码实现

### 思路

1. 空数组返回 0，单元素直接返回它本身（`len == 1` 时无法拆出两个非空区间，必须特判）
2. 拆出两个子区间：`nums[0 .. len-2]` 和 `nums[1 .. len-1]`，分别交给 `robLinear`
3. `robLinear` 用一维 DP 算线性打家劫舍的最大金额
4. 两个结果取较大值返回

### 代码

```java
package gldailycode.dp;

import java.util.Arrays;

public class Leetcode_213 {
    public int rob(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        if (nums.length == 1) {
            return nums[0];
        }

        // 首尾相连：第一间和最后一间不能同时偷
        // 拆成两种情况取较大值：
        //   ① 不偷最后一间 -> 考虑 0 ~ len-2
        //   ② 不偷第一间   -> 考虑 1 ~ len-1
        int robFirst = robLinear(Arrays.copyOfRange(nums, 0, nums.length - 1));
        int robLast = robLinear(Arrays.copyOfRange(nums, 1, nums.length));
        return Math.max(robFirst, robLast);
    }

    // 线性打家劫舍（同 #198）：在 nums 上能偷到的最大金额
    private int robLinear(int[] nums) {
        // ① dp[i]：考虑下标 0 ~ i 的房屋（含 i），能偷到的最大金额
        int[] dp = new int[nums.length];

        // ② 递推公式：dp[i] = max(dp[i - 1], dp[i - 2] + nums[i])
        //    偷 i   -> 第 i-1 间不能偷，只能由 dp[i - 2] 转移
        //    不偷 i -> 最大金额就是前 i-1 间的最优解
        // ③ 初始化：dp[0] 只能偷第 0 间；dp[1] 在两间中取大的
        dp[0] = nums[0];
        if (nums.length > 1) {
            dp[1] = Math.max(nums[0], nums[1]);
        }

        // ④ 遍历顺序：从小到大，dp[i] 依赖 dp[i - 1] 和 dp[i - 2]
        for (int index = 2; index < nums.length; index++) {
            dp[index] = Math.max(dp[index - 1], dp[index - 2] + nums[index]);
        }

        // ⑤ 举例推导：nums = [2,7,9,3,1] -> dp = [2,7,11,11,12]
        return dp[nums.length - 1];
    }
}
```

### 复杂度

- **时间 O(n)**：两个线性 DP，各遍历一次子区间，总长度约 n
- **空间 O(n)**：`copyOfRange` 复制出两个子数组 + 每个 `robLinear` 内部的 `dp` 数组

---

## 关键点

1. **环形拆两段的本质**——「首尾不能同时偷」等价于「要么首参与、要么尾参与、要么都不参与」，而「都不参与」被「首参与的那一段」和「尾参与的那一段」共同覆盖，所以只拆 `[0, len-2]` 和 `[1, len-1]` 两段就穷尽了所有方案，不需要再额外考虑「首尾都不偷」的第三段。
2. **`len == 1` 必须特判**——此时 `copyOfRange(0, 0)` 会得到空数组，`robLinear` 里 `dp[0] = nums[0]` 直接越界，所以单元素要在拆环之前单独返回。
3. **两段子区间都天然非空**——`len >= 2` 时，`[0, len-2]` 长度 `len-1`、`[1, len-1]` 长度 `len-1`，都至少含 1 个元素，所以 `robLinear` 里 `dp[0]` 一定安全，`dp[1]` 的 `if (nums.length > 1)` 只是兜住「子区间长度恰为 1」的边界（原数组长度 2 时）。
4. **`robLinear` 完全复用 #198**——拆环之后剩下的就是标准线性打家劫舍，递推、初始化、遍历顺序与 #198 一字不差，这也是「环形 → 拆线性」套路的通用价值：把新题归约到已解决的旧题。
5. **空间可进一步优化到 O(1)**——`dp[i]` 只依赖 `dp[i-1]` 和 `dp[i-2]`，可用两个滚动变量代替整个数组；但数组写法更贴近五步法推导，理解优先。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#198](https://leetcode.cn/problems/house-robber/) | 打家劫舍 | 线性版本，去掉拆环，直接对原数组跑一遍 DP |
| [#337](https://leetcode.cn/problems/house-robber-iii/) | 打家劫舍 III | 结构从数组变二叉树，需用树形 DP（每个节点记录偷/不偷两个状态） |
