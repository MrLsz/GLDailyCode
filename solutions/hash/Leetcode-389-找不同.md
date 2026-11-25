# LeetCode 389 - Find the Difference（找不同）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [找不同](https://leetcode.cn/problems/find-the-difference/) |
| 类别 | Hash · 计数数组 |
| 关联题目 | #136 只出现一次的数字 · #242 有效的字母异位词 · #268 丢失的数字 |

---

## 题目描述

给定两个字符串 `s` 和 `t`，它们只包含小写字母。

字符串 `t` 由字符串 `s` 随机重排，然后在随机位置添加一个字母。

请找出在 `t` 中被添加的字母。

### 示例

```
输入：s = "abcd", t = "abcde"
输出："e"
解释：'e' 是那个被添加的字母。
```

```
输入：s = "", t = "y"
输出："y"
```

### 约束

- `0 <= s.length <= 1000`
- `t.length == s.length + 1`
- `s` 和 `t` 只包含小写字母

---

## 解题思路

### 核心思想：用长度为 26 的计数数组当哈希表，正负相消找多余字符

`t` 比 `s` 多一个字符，其余字符的出现次数完全相同。所以：

1. 遍历 `s`，把每个字符的出现次数 `+1`；
2. 遍历 `t`，把每个字符的出现次数 `-1`；
3. 一旦某个字符的计数变成**负数**（`< 0`），说明它在 `t` 中比 `s` 多出现了一次——它就是被添加的那个字符。

因为字符集只有 26 个小写字母，用一个 `int[26]` 数组就够了（下标用 `char - 'a'` 映射），比 `HashMap` 更快、更省。

```
s = "abcd", t = "abcde"

遍历 s：a b c d 各 +1 → [1,1,1,1,0,...]
遍历 t：
  'a' → -1 后 = 0，不是负
  'b' → -1 后 = 0，不是负
  'c' → -1 后 = 0，不是负
  'd' → -1 后 = 0，不是负
  'e' → -1 后 = -1 < 0 → 命中，返回 'e'
```

---

## 代码实现

```java
package gldailycode.hash;

public class Leetcode_389 {
    public char findTheDifference(String s, String t) {
        int[] charArray = new int[26];
        for (int index = 0; index < s.length(); index++) {
            charArray[s.charAt(index) - 'a']++;
        }

        char resultChar = 'a';
        for (int index = 0; index < t.length(); index++) {
            charArray[t.charAt(index) - 'a']--;
            if (charArray[t.charAt(index) - 'a'] < 0) {
                resultChar = t.charAt(index);
                break;
            }
        }

        return resultChar;
    }
}
```

### 复杂度

- **时间 O(n)**：`n = t.length`，两次线性遍历（`s` 和 `t` 各一遍）。
- **空间 O(1)**：计数数组长度固定为 26，与输入规模无关。

---

## 关键点

1. **`int[26]` 代替 `HashMap`**：字符集固定为 26 个小写字母，下标用 `char - 'a'` 直接映射到 `0..25`，比哈希表更简洁高效，也是这类「只含小写字母」题目的常见套路。

2. **正负相消的思想**：`s` 里 `+1`、`t` 里 `-1`，所有「两边都出现」的字符最终归零，只有 `t` 多出来的那个字符会变成 `-1`。判断条件是 `< 0` 而不是 `!= 0`——因为多出来的字符计数必然是 `-1`。

3. **`break` 提前退出**：找到第一个计数变负的字符即可返回，无需遍历完整个 `t`（理论上也只会有一个这样的字符）。

4. **`resultChar` 初始 `'a'` 只是占位**：因为 `t.length == s.length + 1`，`t` 至少比 `s` 多一个字符，遍历 `t` 时必然命中一次 `< 0`，`resultChar` 一定会被覆盖；初始值取什么都行，不会真的被返回。

5. **`s` 可能为空**：`s = ""` 时第一个循环不执行，`charArray` 全为 0，直接进入 `t` 的遍历，`t` 唯一那个字符计数变成 `-1` 命中，正确返回。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#136](https://leetcode.cn/problems/single-number/) | 只出现一次的数字 | 同为「找唯一多出的元素」，但用异或 `^` 两两相消，是计数法的位运算版本 |
| [#242](https://leetcode.cn/problems/valid-anagram/) | 有效的字母异位词 | 同为计数数组统计字符，但目的是「判断两串字符计数是否完全相同」 |
| [#268](https://leetcode.cn/problems/missing-number/) | 丢失的数字 | 同为「找缺失/多出的元素」，范围是 `[0,n]` 的整数，用求和差值定位 |
