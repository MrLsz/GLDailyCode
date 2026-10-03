# LeetCode 66 - Plus One（加一）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | https://leetcode.cn/problems/plus-one/ |
| 类别 | 数组 |
| 关联题目 | #989 数组形式的整数加法 |

---

## 题目描述

给定一个由整数组成的非空数组所表示的非负整数，在该数的基础上加一。

最高位数字存放在数组的首位，数组中每个元素只存储单个数字。你可以假设除了整数 0 之外，这个整数不会以零开头。

### 示例

```
输入：digits = [1,2,3]
输出：[1,2,4]
解释：输入数组表示数字 123。
```

```
输入：digits = [4,3,2,1]
输出：[4,3,2,2]
```

```
输入：digits = [9]
输出：[1,0]
解释：9 + 1 = 10，最高位需要进位补一位。
```

### 约束

- `1 <= digits.length <= 100`
- `0 <= digits[i] <= 9`
- `digits` 不包含前导零（整数 0 本身除外）

---

## 解题思路

### 核心思想：模拟加法进位

把「加一」看成一次从最低位开始的进位操作。用一个进位变量 `flagValue`，初始值为 1（等价于 +1 的那一步），从最低位（数组末尾）向最高位（数组开头）逐位相加：

1. `tempValue = 当前位 + 进位`
2. 当前位的新值 = `tempValue % 10`（满 10 只保留个位）
3. 新的进位 = `tempValue / 10`（满 10 进 1）

遍历结束后，如果进位还不为 0（比如 999 + 1），说明最高位也溢出了，就在最前面补一位进位。

因为是从低位往高位处理，而结果要按「高位在前」输出，所以用 `Deque` 的 `addFirst` 把每位结果插到队首，天然保证顺序；最后用 `stream` 转成 `int[]`。

### 推演

示例 1：`digits = [1,2,3]`，`flagValue` 初始 = 1

```text
index=2: tempValue = 3+1 = 4，结果位 4，进位 0
index=1: tempValue = 2+0 = 2，结果位 2，进位 0
index=0: tempValue = 1+0 = 1，结果位 1，进位 0
循环结束 flagValue=0，不补位
结果 [1,2,4]
```

示例 2：`digits = [9,9,9]`

```text
index=2: 9+1=10 -> 结果位 0，进位 1
index=1: 9+1=10 -> 结果位 0，进位 1
index=0: 9+1=10 -> 结果位 0，进位 1
循环结束 flagValue=1 -> addFirst(1)
结果 [1,0,0,0]
```

---

## 代码实现

### 思路

1. 空数组直接返回原数组
2. `flagValue` 初始为 1，从最低位（`digits.length - 1`）往前遍历
3. 每位算 `tempValue = 位 + 进位`，结果位 `tempValue % 10` 用 `addFirst` 插队首，进位更新为 `tempValue / 10`
4. 循环结束后若进位不为 0，`addFirst` 补最高位
5. `deque` 转 `int[]` 返回

### 代码

```java
package gldailycode.array;

import java.util.ArrayDeque;
import java.util.Deque;

public class Leetcode_66 {
    public int[] plusOne(int[] digits) {
        if (digits == null || digits.length == 0) {
            return digits;
        }

        Deque<Integer> deque = new ArrayDeque<>();

        int flagValue = 1;
        for (int index = digits.length - 1; index >= 0; index--) {
            int tempValue = digits[index] + flagValue;
            deque.addFirst(tempValue % 10);
            flagValue = tempValue / 10;
        }

        if (flagValue != 0) {
            deque.addFirst(flagValue);
        }

        return deque.stream().mapToInt(Integer::intValue).toArray();
    }
}
```

### 复杂度

- **时间 O(n)**：从最低位到最高位遍历一遍
- **空间 O(n)**：`deque` 存储结果 + 最终返回的 `int[]`

---

## 关键点

1. **`flagValue` 初始为 1 就是「加一」本身**——把 +1 拆成「最低位先加一个进位 1」，后续全是标准进位运算，不用单独处理「末位 +1」的特殊分支，逻辑统一。
2. **`addFirst` 保证顺序**——倒序遍历数组时先遇到的是低位，而结果要高位在前，`addFirst` 每次把新位插到队首，最后 `deque` 从头到尾正好是「高位 → 低位」。
3. **最高位溢出的处理**——只有全 9 的情形（如 `[9,9,9]`）循环结束后进位才会是 1，此时结果比原数组多一位，需要 `addFirst(flagValue)` 把进位列补到最前。
4. **`% 10` 与 `/ 10` 的配合**——`tempValue % 10` 取个位作为当前位结果，`tempValue / 10` 取十位作为进位，两位分工把「和」拆成「本位 + 进位」，是加法进位模板的标准写法。
5. **`stream().mapToInt(Integer::intValue).toArray()`**——把 `Deque<Integer>` 拆箱转成 `int[]`，`ArrayDeque` 的迭代顺序是从队首到队尾，与结果顺序一致。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#989](https://leetcode.cn/problems/add-to-array-form-of-integer/) | 数组形式的整数加法 | 加的不是固定 1，而是任意整数 k，进位处理通用化 |
