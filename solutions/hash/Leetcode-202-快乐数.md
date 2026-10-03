# LeetCode 202 - Happy Number（快乐数）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | https://leetcode.cn/problems/happy-number/ |
| 类别 | Hash / 循环检测 |
| 关联题目 | #141 环形链表, #142 环形链表 II |

---

## 题目描述

编写一个算法来判断一个数 `n` 是不是快乐数。

「快乐数」定义为：对于一个正整数，每一次将该数替换为它每个位置上的数字的平方和；然后重复这个过程直到这个数变为 1，也可能是**无限循环但始终变不到 1**。如果这个过程结果为 1，那么这个数就是快乐数。

### 示例

```
输入：n = 19
输出：true
解释：
1² + 9² = 82
8² + 2² = 68
6² + 8² = 100
1² + 0² + 0² = 1

输入：n = 2
输出：false
解释：
2² = 4 → 16 → 37 → 58 → 89 → 145 → 42 → 20 → 4 ... 陷入循环
```

### 约束

- `1 <= n <= 2^31 - 1`

---

## 解题思路

### 核心思想：HashSet 检测循环

快乐数的迭代过程只有两种结局：

1. 最终得到 `1`，是快乐数
2. 陷入一个不含 `1` 的循环，永远到不了 1

所以问题转化为：**检测迭代序列里是否出现了重复的数字**。用一个 `HashSet` 记录已经出现过的数，一旦某个数第二次出现，说明已经进入循环，直接返回 `false`；中途遇到 `1` 就返回 `true`。

```
while (true):
    num = 各位平方和(num)
    if num == 1      → 是快乐数，返回 true
    if num 在 set 中 → 出现循环，返回 false
    set.add(num)     → 记录，继续下一轮
```

> **为什么一定会循环而不是无限增大**：`n` 最多 10 位（`2^31-1`），各位平方和最大是 10×9²=810；之后再迭代会迅速降到 3 位数以下。数字永远不会无界增长，所以要么到 1，要么落入有限个数字构成的循环。

### `calculate` 逐位平方和

```text
calculate(num):
  resultNum = 0
  while num != 0:
    temp = num % 10     // 取最低位
    num  = num / 10     // 去掉最低位
    resultNum += temp * temp
  return resultNum
```

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(log n) — 每轮 `calculate` 按位数逐位处理，位数是 log n 量级；迭代轮数有界 |
| 空间 | O(log n) — HashSet 最多存一轮循环里的所有数，实际规模很小（个位数级别） |

---

## 代码实现

### Java

```java
package gldailycode.hash;

import java.util.HashSet;
import java.util.Set;

public class Leetcode_202 {
    public boolean isHappy(int n) {
        Set<Integer> dataSet = new HashSet<>();

        int num = n;
        while (true) {
            num = calculate(num);
            if (num == 1) {
                return true;
            }

            if (dataSet.contains(num)) {
                return false;
            }

            dataSet.add(num);
        }
    }

    public int calculate(int num) {
        int resultNum = 0;
        while (num != 0) {
            int temp = num % 10;
            num = num / 10;

            resultNum += temp * temp;
        }

        return resultNum;
    }
}
```

**写法要点**：

- `while (true)` 配合三个出口：`num == 1` 返回 `true`、`dataSet.contains(num)` 返回 `false`、其余继续迭代——循环结构清晰
- 先判 `num == 1` 再判重复：`1` 本身不需要进 set，遇到 1 立即结束
- `calculate` 用 `num % 10` 取个位、`num / 10` 右移一位，循环直到 `num == 0`，天然处理了「0」的平方和（`0² = 0` 无影响）
- `calculate` 抽成独立方法，把「计算平方和」和「判断快乐数」两个职责分开

---

## 关键点总结

1. **转化为循环检测**：快乐数要么到 1，要么陷入不含 1 的循环，用 `HashSet` 记历史值判重
2. **数字不会无限增大**：各位平方和会迅速收敛到有限范围，这是「用 set 不会溢出」的前提
3. **判重顺序**：先判 `== 1` 再判 `contains`，遇到 1 立即返回，避免把 1 也当成循环
4. **逐位拆分**：`% 10` + `/ 10` 是拆分整数各位的标准写法
5. **快慢指针思路（关联）**：本题本质和 #141 环形链表同构，也可用快慢指针在 O(1) 额外空间内判循环
