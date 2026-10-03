# LeetCode 55 - Jump Game（跳跃游戏）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | https://leetcode.cn/problems/jump-game/ |
| 类别 | 数组（贪心求解） |
| 关联题目 | #45 跳跃游戏 II |

---

## 题目描述

给定一个非负整数数组 `nums`，你最初位于数组的第一个下标。数组中的每个元素代表你在该位置可以跳跃的**最大长度**。

判断你是否能够到达最后一个下标。

### 示例

```
输入：nums = [2,3,1,1,4]
输出：true
解释：从 0 跳 1 步到 1，再跳 3 步到最后一个下标。
```

```
输入：nums = [3,2,1,0,4]
输出：false
解释：无论怎么跳，最远只能到下标 3。下标 3 的跳跃长度是 0，
     无法越过它到达下标 4。
```

### 约束

- `1 <= nums.length <= 10^4`
- `0 <= nums[i] <= 10^5`

---

## 解题思路

### 核心思想：维护「最远可达位置」

不需要逐条路径去搜索，只需要维护一个变量 `maxIndex`，表示**从起点出发，一路能跳到的最远下标**。

从头遍历每个位置 `index`：

1. 如果 `index > maxIndex`，说明当前位置已经落在最远可达范围之外，走不到这里，直接返回 `false`
2. 否则从 `index` 出发，最多能跳到 `index + nums[index]`，用它去更新 `maxIndex`

遍历结束都没有断，说明能一路走到最后，返回 `true`。

贪心的正确性在于：能到达 `index`，就一定能到达 `0 .. index` 之间的任意位置（因为是一格一格连续跳过来的），所以只要盯住「最远能到哪」这一个量就够了，中间的每个可达位置都能成为新的起跳点。

### 推演

示例 1：`nums = [2,3,1,1,4]`

```text
index=0: maxIndex 初始 = nums[0] = 2；0 <= 2，0+2=2 不更新
index=1: 1 <= 2，1+3=4 > 2 -> maxIndex = 4
index=2: 2 <= 4，2+1=3 不更新
index=3: 3 <= 4，3+1=4 不更新
index=4: 4 <= 4，4+4=8 -> maxIndex = 8
遍历结束 -> true
```

示例 2：`nums = [3,2,1,0,4]`

```text
index=0: maxIndex = 3，0+3=3
index=1: 1 <= 3，1+2=3 不更新
index=2: 2 <= 3，2+1=3 不更新
index=3: 3 <= 3，3+0=3 不更新
index=4: 4 > 3 -> 返回 false
```

---

## 代码实现

### 思路

1. 空数组直接返回 `true`——没有需要跨越的位置，天然可达
2. `maxIndex` 初始化为 `nums[0]`——从起点 0 出发，一步最多跳到 `nums[0]`
3. 遍历每个位置：`index > maxIndex` 说明不可达，返回 `false`；否则用 `index + nums[index]` 尝试扩展 `maxIndex`
4. 遍历完返回 `true`

### 代码

```java
package gldailycode.array;

public class Leetcode_55 {
    public boolean canJump(int[] nums) {
        if (nums == null || nums.length == 0) {
            return true;
        }

        int maxIndex = nums[0];
        for (int index = 0; index < nums.length; index++) {
            if (index > maxIndex) {
                return false;
            }

            if (index + nums[index] > maxIndex) {
                maxIndex = index + nums[index];
            }
        }

        return true;
    }
}
```

### 复杂度

- **时间 O(n)**：数组只遍历一遍
- **空间 O(1)**：只用一个 `maxIndex` 变量

---

## 关键点

1. **`maxIndex` 的含义**——它始终表示「从起点 0 出发，已知能跳到的最远下标」，不是「当前位置能跳多远」。每次到达一个可达位置 `index`，都用 `index + nums[index]` 尝试把它往右推。
2. **`index > maxIndex` 是不可达的判定**——一旦当前位置超过了最远可达范围，说明从起点怎么跳都够不到这里，后面的位置更够不到，直接返回 `false` 即可，不需要继续算。
3. **为什么贪心不会漏解**——能跳到 `index` 就必然能跳到 `0 .. index` 的每一格（连续跳跃的中间点都可达），所以不存在「某个中间点更优、必须绕路」的情况，维护单一最远值就覆盖了所有可能性。
4. **`maxIndex` 初始化为 `nums[0]`**——起跳点固定是下标 0，第一步最多到 `nums[0]`，这是最远可达的初始上界。
5. **边界天然覆盖**——`[0]` 时 `maxIndex = 0`，循环里 `index=0` 不触发 `0 > 0`，返回 `true`（已在终点）；缺 0 或最后一个位置跳不到时，会被 `index > maxIndex` 兜住。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#45](https://leetcode.cn/problems/jump-game-ii/) | 跳跃游戏 II | 不只要判断能否到达，还要求出到达终点的最小跳跃次数 |
