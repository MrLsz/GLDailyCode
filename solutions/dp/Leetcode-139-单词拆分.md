# Leetcode-139-单词拆分

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [单词拆分](https://leetcode.cn/problems/word-break/) |
| 类别 | DP |
| 关联题目 | #140 单词拆分 II、#518 零钱兑换 II、#472 连接词 |

---

## 题目描述

给你一个字符串 `s` 和一个字符串列表 `wordDict` 作为字典，请判断 `s` 是否可以被空格拆分成一个或多个在字典中出现的单词。

说明：拆分时可以重复使用字典中的单词。

示例：

```
输入: s = "leetcode", wordDict = ["leet", "code"]
输出: true
解释: 返回 true 因为 "leetcode" 可以被拆分成 "leet code"。
```

```
输入: s = "applepenapple", wordDict = ["apple", "pen"]
输出: true
解释: 返回 true 因为 "applepenapple" 可以被拆分成 "apple pen apple"，单词可以重复使用。
```

```
输入: s = "catsandog", wordDict = ["cats", "dog", "sand", "and", "cat"]
输出: false
```

约束：

- `1 <= s.length <= 300`
- `1 <= wordDict.length <= 1000`
- `1 <= wordDict[i].length <= 20`
- `s` 和 `wordDict[i]` 仅由小写英文字母组成
- `wordDict` 中所有字符串互不相同

## 解题思路

这是一个「完全背包」变体：字典里的单词可以无限次使用，问能否正好「装满」字符串 `s`。用五步法拆解：

1. `dp[i]` 表示 `s` 的前 `i` 个字符（即 `s[0..i-1]`）能否由 `wordDict` 拼接而成；
2. 递推：若 `s` 的某个后缀 `s[startIndex..i-1]` 正好等于字典里的单词 `word`，且前面 `s[0..startIndex-1]` 能拼出，则 `dp[i] = dp[startIndex]`；
3. 初始化：`dp[0] = true`（空串可以拼出，是递推的起点）；
4. 遍历顺序：外层 `i` 从 1 到 `s.length()` 定前缀长度，内层遍历字典每个单词；
5. 返回 `dp[s.length()]`。

关键技巧在于内层不枚举「分割点」，而是枚举「字典单词」，用 `startIndex = i - word.length()` 反推出单词的起点，再 `substring` 精确比对，天然保证了单词顺序的正确性。

## 代码实现

```java
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        if (s == null || wordDict == null) {
            return false;
        }

        // ① dp[i]：s 的前 i 个字符（s[0..i-1]）能否由 wordDict 拼接而成
        // ② 递推公式：若 s[startIndex..i-1] 等于某个单词 word，则 dp[i] = dp[startIndex]
        boolean[] dp = new boolean[s.length() + 1];

        // ③ 初始化：dp[0] = true（空串可以拼出，是递推的起点）
        dp[0] = true;

        // ④ 遍历顺序：i 从 1 到 s.length()（先定前缀长度），内层遍历字典每个单词
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < wordDict.size(); j++) {
                if (dp[i]) {
                    continue; // 当前前缀已能拼出，跳过
                }

                String word = wordDict.get(j);
                int startIndex = i - word.length();
                if (startIndex < 0) {
                    continue; // 单词比当前前缀还长，不可能匹配
                }

                String tempString = s.substring(startIndex, startIndex + word.length());
                if (tempString.equals(word)) {
                    dp[i] = dp[startIndex]; // 前缀末尾正好是 word，看前面部分能否拼出
                }
            }
        }

        // ⑤ 举例推导：s="leetcode", wordDict=["leet","code"] -> dp[4]=true, dp[8]=true
        return dp[s.length()];
    }
}
```

复杂度：时间 O(n·m·L)（`n` 为 `s` 长度、`m` 为字典单词数、`L` 为平均单词长度，`substring` + `equals` 各 O(L)）；空间 O(n)。

## 关键点

1. **内层枚举「单词」而不是「分割点」**：通过 `startIndex = i - word.length()` 反推单词起点，`substring(startIndex, i)` 与 `word` 精确比对，比「枚举所有可能的分割位置再查 Set」更直观，也天然约束了单词顺序。
2. **`dp[0] = true` 是空串基准**：任何以某个单词开头的合法拆分，最终都依赖「前面为空串也能拼出」，所以空串必须置 true。
3. **`if (dp[i]) continue` 是剪枝**：一旦当前前缀已确认为 true，就没必要再试后面的单词了，直接跳出本轮内层。
4. **完全背包的体现**：单词可重复使用，所以是「先遍历容量（前缀长度 i）、再遍历物品（单词）」，每个 `dp[i]` 可以反复被不同的 `word` 更新。
5. **区别于 #518 零钱兑换 II**：#518 求「组合数」要累加 `dp[i] += dp[i-coin]`，本题求「可行性」只要布尔转移 `dp[i] = dp[startIndex]`；且单词顺序敏感，用 substring 精确匹配来保证。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #140 | 单词拆分 II | 不只判断能不能拆，还要输出所有拆分方案，改用回溯 + 记忆化 |
| #518 | 零钱兑换 II | 同为完全背包「装满」问题，但求组合数用加法累加，且硬币顺序无关 |
| #472 | 连接词 | 单词本身由其他单词拼接，套用本题判断 + 排序去重 |
