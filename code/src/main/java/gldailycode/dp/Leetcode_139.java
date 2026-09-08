package gldailycode.dp;

import java.util.List;

public class Leetcode_139 {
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
