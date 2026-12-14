# LeetCode 438 - Find All Anagrams in a String（找到字符串中所有字母异位词）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [找到字符串中所有字母异位词](https://leetcode.cn/problems/find-all-anagrams-in-a-string/) |
| 类别 | 哈希 · 滑动窗口 |

---

## 题目描述

给定两个字符串 `s` 和 `p`，找到 `s` 中所有 `p` 的异位词子串，返回这些子串的起始索引。不考虑答案输出的顺序。异位词指由相同字母重排列形成的字符串（包括相同的字符串）。

### 示例

```
输入：s = "cbaebabacd", p = "abc"
输出：[0,6]
解释：起始索引 0 的子串 "cba" 和索引 6 的子串 "bac" 都是 "abc" 的异位词。
```

```
输入：s = "abab", p = "ab"
输出：[0,1,2]
```

### 约束

- `1 <= s.length, p.length <= 3 * 10^4`
- `s` 和 `p` 仅包含小写字母

---

## 解题思路

### 核心思想：定长滑动窗口 + 26 桶计数比较

异位词的本质是「字母频次完全相同」。`p` 的异位词长度固定为 `pLen`，所以在 `s` 上维护一个长度为 `pLen` 的窗口，窗口每右移一步：

- 右侧进入一个字符，对应桶 `+1`；
- 左侧滑出一个字符，对应桶 `-1`；
- 若窗口计数数组与 `p` 的计数数组相等，当前位置就是答案。

小写字母只有 26 种，两个长度 26 的数组比较是 O(26) = O(1) 常数级，总复杂度 O(n·26)。

走查 `s = "cbaebabacd", p = "abc"`：

```
初始窗口 [0,2]："cba" → sCount = {a:1,b:1,c:1} == pCount → 记录 0
窗口右移到 [1,3]："bae" → b:{a:1,b:1,c:0,e:1} ≠ pCount
[2,4] "aeb" ≠；[3,5] "eba" ≠；[4,6] "bab" ≠；[5,7] "aba" ≠
[6,8]："bac" → 相等 → 记录 6
结果 = [0, 6] ✓
```

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n · 26) ≈ O(n) — 每步滑动做一次 26 桶比较 |
| 空间 | O(26) — 两个计数数组 |

---

## 代码实现

### 思路

1. 先把 `s` 前 `pLen` 个字符与 `p` 分别建 26 桶计数，比较一次；
2. 之后窗口右端 `i` 从 `pLen` 扫到末尾：`sCount[s[i]]++`、`sCount[s[i-pLen]]--`，再比较；
3. 相等则记录 `i - pLen + 1`。

### 代码

```java
public List<Integer> findAnagrams(String s, String p) {
    List<Integer> result = new ArrayList<>();
    int sLen = s.length();
    int pLen = p.length();
    if (sLen < pLen) {
        return result;
    }

    int[] sCount = new int[26];
    int[] pCount = new int[26];
    for (int i = 0; i < pLen; i++) {
        sCount[s.charAt(i) - 'a']++;
        pCount[p.charAt(i) - 'a']++;
    }
    if (Arrays.equals(sCount, pCount)) {
        result.add(0);
    }

    for (int i = pLen; i < sLen; i++) {
        sCount[s.charAt(i) - 'a']++;
        sCount[s.charAt(i - pLen) - 'a']--;
        if (Arrays.equals(sCount, pCount)) {
            result.add(i - pLen + 1);
        }
    }
    return result;
}
```

---

## 关键点

1. **定长窗口是本题的简化之处**：`p` 的异位词长度恒为 `pLen`，不需要一般滑动窗口的「伸缩」逻辑，每步一进一出即可。

2. **用计数数组而非排序**：对每个窗口排序是 O(n·m log m)，会超时；26 桶计数把「是否异位」化为数组相等判断，比较是 O(26) 常数。

3. **先处理第一个窗口再滑动**：初始窗口单独建桶并判断，之后的每步只做 `++` / `--` 增量更新，避免每步重建数组。

4. **答案记录的是起点下标**：窗口右端为 `i` 时窗口区间是 `[i - pLen + 1, i]`，所以记录 `i - pLen + 1`，注意别写成 `i`。

5. **进阶优化——差值计数 / match 变量**：可以维护 `differ`（频次不同的字母种数）或 `count` 变量，把比较从 O(26) 降为 O(1)，但 26 常数在 `n ≤ 3×10⁴` 下已足够快，可读性优先。
