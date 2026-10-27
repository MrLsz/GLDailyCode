# Leetcode-605-种花问题

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [种花问题](https://leetcode.cn/problems/can-place-flowers/) |
| 类别 | 贪心 |
| 关联题目 | #55 跳跃游戏、#455 分发饼干、#649 Dota2 参议院 |

---

## 题目描述

假设有一个很长的花坛，一部分地块种植了花，另一部分却没有。可是，花不能种植在相邻的地块上，它们会争夺水源，两者都会死去。

给你一个整数数组 `flowerbed` 表示花坛，由若干 `0` 和 `1` 组成，其中 `0` 表示没种植花，`1` 表示种植了花。另有一个数 `n`，能否在不打破种植规则的情况下种入 `n` 朵花？能则返回 `true`，不能则返回 `false`。

示例：

```
输入：flowerbed = [1,0,0,0,1], n = 1
输出：true
```

```
输入：flowerbed = [1,0,0,0,1], n = 2
输出：false
```

约束：

- `1 <= flowerbed.length <= 2 * 10^4`
- `flowerbed[i]` 为 `0` 或 `1`
- `flowerbed` 中不存在相邻的两朵花
- `0 <= n <= flowerbed.length`

## 解题思路

这是典型的贪心题：**只要当前位置能种就种**，从左到右扫一遍，看最终能不能种满 `n` 朵。

判断一个位置 `index` 能否种花，需要同时满足三个条件：

1. 当前位置是空地（`flowerbed[index] == 0`）；
2. 左边没有花（`index == 0` 或者 `flowerbed[index - 1] == 0`）；
3. 右边没有花（`index == flowerbed.length - 1` 或者 `flowerbed[index + 1] == 0`）。

为什么「能种就种」是最优的（贪心的正确性）？因为题目只问「能不能种下 n 朵」，不要求最大化或最小化。从左往右，遇到一个能种的位置立刻种下，不会让后续的种植机会变差——它最多占用「自己」这个位置，反而因为种下了花，把「左边一位」也挡掉了（本来左边也不可能种，因为种了当前位后左边相邻就受限了）。实际上「能种就种」保证尽可能多地提前消耗可种的位置，是最贪也最优的策略。

边界处理是关键：数组两端的「越界」位置天然相当于没有花（`index == 0` 的左边、`length - 1` 的右边都是空），所以用 `index == 0` 和 `index == length - 1` 分别短路掉左、右的判断，避免数组越界。

还有两个提前返回的优化：

- `n == 0` 直接返回 `true`——不需要种任何花，一定可行；
- 遍历中每 `n--` 一次就检查 `n == 0`，一旦种满立即返回 `true`，不用扫完整个数组。

以 `flowerbed = [1,0,0,0,1], n = 1` 为例：

```text
index=0: 是 1，跳过
index=1: 是 0，但左边 index=0 是 1，不能种
index=2: 是 0，左边 index=1 是 0，右边 index=3 是 0 → 种下，n 从 1 变 0 → 返回 true
```

复杂度：时间 O(n)（一次遍历）；空间 O(1)（原地修改，无额外空间）。

## 代码实现

```java
package gldailycode.array;

public class Leetcode_605 {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        if (n == 0) {
            return true;
        }

        if (flowerbed == null || flowerbed.length == 0) {
            return false;
        }

        for (int index = 0; index < flowerbed.length; index++) {
            if (flowerbed[index] == 0) {
                if ((index == 0 || flowerbed[index - 1] == 0) 
                    && (index == flowerbed.length - 1 || flowerbed[index + 1] == 0)) {
                    flowerbed[index] = 1;
                    n--;
                }

                if (n == 0) {
                    return true;
                }
            }
        }

        return false;
    }
}
```

## 关键点

1. **贪心「能种就种」**：题目只问可行性，从左到右遇到能种的位置立即种下即可，不会让后续变差，是最优策略。
2. **三个条件缺一不可**：当前是空地 + 左边无花 + 右边无花。左、右边界用 `index == 0` / `index == length - 1` 短路，天然视为「无花」，避免越界。
3. **`n == 0` 提前返回 `true`**：种满即返回，不用扫完，也省掉 `n == 0` 的空请求场景。
4. **原地标记 `flowerbed[index] = 1`**：种下的位置要改成 1，否则后续判断会把已种的位置当空地、可能重复种到相邻位。
5. **空数组且 n > 0 返回 `false`**：`n == 0` 先判、空数组再判，顺序不能反——`n > 0` 且花坛为空，自然种不下。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #55 | 跳跃游戏 | 同为贪心可行性判断，维护「能到的最远位置」 |
| #455 | 分发饼干 | 贪心「排序 + 双指针」的入门题 |
| #649 | Dota2 参议院 | 贪心 + 队列模拟的进阶题 |
