# Leetcode-438-找到字符串中所有字母异位词

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [找到字符串中所有字母异位词](https://leetcode.cn/problems/find-all-anagrams-in-a-string/) |
| 类别 | 滑动窗口 |
| 关联题目 | #567 字符串的排列、#76 最小覆盖子串、#242 有效的字母异位词 |

---

## 题目描述

给定两个字符串 `s` 和 `p`，找到 `s` 中所有 `p` 的**异位词**的子串，返回这些子串的起始索引。不考虑答案输出的顺序。

**异位词**指由相同字母重排列形成的字符串（包括相同的字符串）。

示例：

```
输入: s = "cbaebabacd", p = "abc"
输出: [0,6]
解释: 起始索引等于 0 的子串是 "cba"，它是 "abc" 的异位词；起始索引等于 6 的子串是 "bac"，它是 "abc" 的异位词
```

```
输入: s = "abab", p = "ab"
输出: [0,1,2]
解释: 起始索引等于 0、1、2 的子串分别是 "ab"、"ba"、"ab"，都是 "ab" 的异位词
```

约束：

- `1 <= s.length, p.length <= 3 * 10^4`
- `s` 和 `p` 仅包含小写字母

## 解题思路

这是「固定窗口滑动窗口 + 计数数组」的典型题。判断一个窗口是不是异位词，本质是判断「窗口内每个字符的出现次数」和「p 里每个字符的出现次数」是否完全一致。因为字符只有小写字母 26 种，用两个长度为 26 的 `int[]` 计数数组即可，比 HashMap 更快更省。

整体流程分三步：

1. **统计 p 的频率**：`pCountArray[p.charAt(i) - 'a']++`，得到 p 的字符计数；
2. **初始化窗口**：统计 s 前 `p.length()` 个字符的频率到 `sCountArray`，若和 `pCountArray` 相等，说明位置 0 是异位词起点；
3. **滑动窗口**：窗口右移一位，`sCountArray[滑出字符]--`、`sCountArray[新进字符]++`，再比较两个数组是否相等，相等则记录起点 `index - p.length() + 1`。

`Arrays.equals` 一步完成两个计数数组的比较，正是「异位词 = 字符频率相同」的直接表达。

以 `s = "cbaebabacd", p = "abc"` 为例：

```text
pCountArray: a=1, b=1, c=1

初始化窗口 [0,3) = "cba" → sCountArray 也是 a=1,b=1,c=1，相等 → 记录 0
窗口右移 [1,4) = "bae" → 减去 'c'、加上 'e'，不相等
窗口右移 [2,5) = "aeb" → 不相等
... 直到 [6,9) = "bac" → 减去 'e'、加上 'a'，a=1,b=1,c=1，相等 → 记录 6
结果 [0, 6]
```

复杂度：时间 O(n)（p 统计 O(p.length)，滑动窗口每个字符进出各一次，每次比较 O(26) 常数）；空间 O(1)（两个固定 26 大小的计数数组，与输入规模无关）。

## 代码实现

```java
package gldailycode.string;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Leetcode_438 {
    public List<Integer> findAnagrams(String s, String p) {
        if (s == null || s.isEmpty() || p == null || p.isEmpty() || s.length() < p.length()) {
            return new ArrayList<>();
        }

        List<Integer> resultList = new ArrayList<>();
    
        int[] pCountArray = new int[26];
        for (int index = 0; index < p.length(); index++) {
            pCountArray[p.charAt(index) - 'a']++;
        }


        int[] sCountArray = new int[26];
        for (int index = 0; index < p.length(); index++) {
            sCountArray[s.charAt(index) - 'a']++;
        }

        if (Arrays.equals(pCountArray, sCountArray)) {
            resultList.add(0);
        }

        for (int index = p.length(); index < s.length(); index++) {
            sCountArray[s.charAt(index - p.length()) - 'a']--;
            sCountArray[s.charAt(index) - 'a']++;
           if (Arrays.equals(pCountArray, sCountArray)) {
                resultList.add(index - p.length() + 1);
           }
        }

        return resultList;
    }
}
```

## 关键点

1. **计数数组代替 HashMap**：字符只有 26 种小写字母，`int[26]` 用下标映射字符（`ch - 'a'`），比 HashMap 快且省，`Arrays.equals` 直接比较两个数组。
2. **「异位词」=「字符频率一致」**：不关心字符顺序，只关心每个字符出现次数，所以比较两个计数数组即可，不必真的判断重排。
3. **固定窗口的「进一个、出一个」**：窗口右移时 `sCountArray[滑出]--`、`sCountArray[新进]++`，只动两个字符的计数，把窗口频率维护的代价从 O(k) 摊成 O(1)。
4. **初始化窗口单独判断位置 0**：滑动循环从 `p.length()` 开始，所以最开始的窗口（起点 0）要在循环外先比一次，别漏。
5. **起点下标 = `index - p.length() + 1`**：`index` 是当前窗口右边界（新进字符的下标），窗口长度 p.length()，左边界（起点）就是 `index - p.length() + 1`。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #567 | 字符串的排列 | 只判断是否存在（boolean），本题要收集所有起点（List），其余几乎一样 |
| #76 | 最小覆盖子串 | 变长窗口 + 计数，要找覆盖 p 的最短窗口 |
| #242 | 有效的字母异位词 | 判断两个字符串是否异位词，本题的「单次判断」基础版 |
