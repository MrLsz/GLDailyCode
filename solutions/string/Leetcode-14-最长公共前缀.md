# LeetCode 14 - Longest Common Prefix（最长公共前缀）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [最长公共前缀](https://leetcode.cn/problems/longest-common-prefix/) |
| 类别 | 字符串 |

---

## 题目描述

编写一个函数来查找字符串数组中的最长公共前缀。如果不存在公共前缀，返回空字符串 `""`。

### 示例

```
输入：strs = ["flower","flow","flight"]
输出："fl"
```

```
输入：strs = ["dog","racecar","car"]
输出：""
解释：输入不存在公共前缀。
```

### 约束

- `1 <= strs.length <= 200`
- `0 <= strs[i].length <= 200`
- `strs[i]` 仅由小写英文字母组成

---

## 解题思路

### 核心思想：以第一个串为候选前缀，逐串「削短」

把 `strs[0]` 当作候选公共前缀，然后依次检查后面的每个字符串：

- 如果某个串以 `prefix` 开头，说明 `prefix` 对它是够用的，继续检查下一个；
- 如果不是，就把 `prefix` 砍掉最后一个字符再试，直到它成为该串的前缀；
- 若 `prefix` 被砍成空串，直接返回 `""`，无需继续。

```
strs = ["flower","flow","flight"]
prefix = "flower" → "flow" 不以其开头，砍成 "flowe"
"flow" 不以 "flowe" 开头 → "flow"
"flow" 以 "flow" 开头 ✓ → 检查 "flight"
"flight" 不以 "flow" 开头 → "flo" → "fl" ✓
结果 = "fl"
```

这本质上就是「纵向比较」的实现变体：所有字符串在位置 `i` 上的字符必须一致，前缀最长只能到第一个不一致的位置。

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(S) — S 为所有字符串的字符总数，最坏每个字符都比较一次 |
| 空间 | O(1) — `substring` 每次只截短一位 |

---

## 代码实现

### 思路

1. 取 `strs[0]` 为初始 `prefix`；
2. 从第二个串开始逐个用 `startsWith` 检查，不匹配就 `substring` 砍尾重试；
3. `prefix` 变为空串时立即返回 `""`；全部匹配完成则返回 `prefix`。

### 代码

```java
public String longestCommonPrefix(String[] strs) {
    String prefix = strs[0];
    for (int i = 1; i < strs.length; i++) {
        while (!strs[i].startsWith(prefix)) {
            prefix = prefix.substring(0, prefix.length() - 1);
            if (prefix.isEmpty()) {
                return "";
            }
        }
    }
    return prefix;
}
```

---

## 关键点

1. **以第一个串为起点**：公共前缀不可能超过任意一个字符串，而 `strs[0]` 就是天然的上界候选，之后只会变短不会变长，保证了正确性。

2. **`startsWith` + 截短** 的循环结构非常简洁：内层 `while` 处理单个串的匹配失败，外层 `for` 扫描全部字符串，两层嵌套的总比较次数就是字符总数级别。

3. **空串短路返回**：一旦 `prefix` 砍成空串还匹配失败，说明至少有一个串是空串或首字符就不一致，公共前缀必为空，直接 `return ""` 避免后续无意义计算。

4. **只含小写字母的隐含优势**：字符集小且有序，若有需要也可以用「先求最短串长度、再二分前缀长度」的做法，复杂度 O(S·log m)，但在本数据规模下截短法更直观。

5. **注意数组只有一个元素的情况**：循环不执行，直接返回 `strs[0]` 自身，天然正确；`strs[0]` 为空串时，后续 `startsWith("")` 恒为真，也返回空串，无需特判。
