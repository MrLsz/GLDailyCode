# LeetCode 140 - Word Break II（单词拆分 II）

| 项目 | 内容 |
|------|------|
| 难度 | Hard |
| 链接 | [单词拆分 II](https://leetcode.cn/problems/word-break-ii/) |
| 类别 | 回溯 · 记忆化 |
| 关联题目 | #139 单词拆分 · #131 分割回文串 · #472 连接词 |

---

## 题目描述

给定一个字符串 `s` 和一个字符串字典 `wordDict`，在字符串 `s` 中增加空格来构建一个句子，使得句子中所有的单词都在词典中。以**任意顺序**返回所有这些可能的句子。

注意：词典中的同一个单词可能在分段中被重复使用多次。

### 示例

```
输入：s = "catsanddog", wordDict = ["cat","cats","and","sand","dog"]
输出：["cats and dog","cat sand dog"]
```

```
输入：s = "pineapplepenapple", wordDict = ["apple","pen","applepen","pine","pineapple"]
输出：["pine apple pen apple","pineapple pen apple","pine applepen apple"]
解释：注意你可以重复使用字典中的单词。
```

```
输入：s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
输出：[]
```

### 约束

- `1 <= s.length <= 20`
- `1 <= wordDict.length <= 1000`
- `1 <= wordDict[i].length <= 10`
- `s` 和 `wordDict[i]` 仅有小写英文字母组成
- `wordDict` 中所有字符串互不相同

---

## 解题思路

### 核心思想：回溯枚举所有切分点 + 记忆化去重

和 #139「只判断能不能拆」不同，本题要**列出所有拆分方案**，所以必须枚举。思路是回溯：

- 从 `start` 出发，枚举每个可能的单词结尾 `end`；
- 若 `s[start..end]` 在字典中，把它作为当前单词，递归处理剩余子串 `s[end..]`；
- 把当前单词和递归返回的「剩余部分的所有拆分」一一拼接，得到以当前单词开头的所有句子。

朴素回溯会在同一位置反复计算剩余子串的拆分（尤其 `s` 有大量重叠前缀时），所以用 `Map<Integer, List<String>>` 记忆化：**每个 `start` 位置只算一次**，后续直接取缓存。

```
s = "catsanddog", wordDict = ["cat","cats","and","sand","dog"]

dfs(0)：枚举 end，找到 "cat"(end=3) 和 "cats"(end=4)
  ├─ "cat"  → dfs(3) → 找到 "sand" → dfs(7) → "dog" → ["sand dog"] → 得 "cat sand dog"
  └─ "cats" → dfs(4) → 找到 "and"  → dfs(7) → 复用缓存 ["dog"] → 得 "cats and dog"

结果：["cat sand dog", "cats and dog"]
```

`dfs(7)` 被 `dfs(3)` 和 `dfs(4)` 两次引用，记忆化后只算一遍。

---

## 代码实现

### 思路

1. 字典转成 `HashSet` 加速查询，`memo` 缓存「每个 `start` 出发的所有拆分」；
2. `dfs(start)` 返回 `s[start..]` 的全部拆分结果：若 `start` 已到末尾，返回含一个空串的列表（表示「后面没有更多单词」，作为拼接的哨兵）；
3. 枚举 `end`，命中字典单词就递归 `dfs(end)`，把当前单词与后缀拆分拼接（后缀为空串时直接就是单词本身，否则加空格）；
4. 结果写入 `memo` 再返回。

### 代码

```java
public List<String> wordBreak(String s, List<String> wordDict) {
    Set<String> wordSet = new HashSet<>(wordDict);
    Map<Integer, List<String>> memo = new HashMap<>();
    return dfs(s, 0, wordSet, memo);
}

private List<String> dfs(String s, int start, Set<String> wordSet, Map<Integer, List<String>> memo) {
    if (memo.containsKey(start)) {
        return memo.get(start);
    }

    List<String> result = new ArrayList<>();
    if (start == s.length()) {
        result.add("");
        return result;
    }

    for (int end = start + 1; end <= s.length(); end++) {
        String word = s.substring(start, end);
        if (wordSet.contains(word)) {
            List<String> suffixList = dfs(s, end, wordSet, memo);
            for (String suffix : suffixList) {
                if (suffix.isEmpty()) {
                    result.add(word);
                } else {
                    result.add(word + " " + suffix);
                }
            }
        }
    }

    memo.put(start, result);
    return result;
}
```

### 复杂度

- **时间 O(n · 2ⁿ)**：`n = s.length()`。结果数量最坏是 2ⁿ 级别（每个位置都可切分），每个结果需拼接 O(n)；记忆化避免了子问题的重复计算。
- **空间 O(n · 2ⁿ)**：`memo` 存储所有子串的拆分结果，与结果数量同阶。

---

## 关键点

1. **空串哨兵 `[""]`**：`start == s.length()` 时返回 `[""]`，是为了让上层拼接时能区分「后面还有单词」和「单词正好结束」——后缀为空串就只加单词本身（`word`），否则加空格（`word + " " + suffix`）。没有这个哨兵，拼接逻辑会多出边界判断。

2. **记忆化是「自顶向下的 DP」**：`memo[start]` 就是「`s[start..]` 的所有拆分」，和 #139 的 `dp[i]`（前 i 个字符能否拆分）是同一件事的两种视角——#139 只要布尔可行性，本题要完整结果，所以记忆化的 `value` 是 `List<String>` 而非 `boolean`。

3. **`HashSet` 加速查字典**：`wordSet.contains(word)` 是 O(L)（L 为单词长度），比每次遍历 `wordDict` 找匹配快得多；`s.length ≤ 20` 时字典可能有 1000 个词，直接遍历会慢。

4. **与 #139 的关系**：同一道题的「判断版」和「枚举版」。#139 用 dp 数组自底向上只判可行性；本题必须回溯枚举所有切分，记忆化只是防止重复枚举同一子串。

5. **空结果天然返回 `[]`**：若某个子串无法被任何字典单词切开（如 `"catsandog"` 的 `"og"`），`result` 为空，上层拼接时 `for (suffix : suffixList)` 不执行，该分支自然不产生句子，最终整体返回空列表。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#139](https://leetcode.cn/problems/word-break/) | 单词拆分 | 只判断能否拆分，用 dp 数组自底向上求布尔值，不枚举具体方案 |
| [#131](https://leetcode.cn/problems/palindrome-partitioning/) | 分割回文串 | 同为回溯枚举所有分割，但合法性判断是「子串是回文」而非「在字典中」 |
| [#472](https://leetcode.cn/problems/concatenated-words/) | 连接词 | 单词由其他单词拼接而成，套用「能否拆分」的判断并排序去重 |
