package gldailycode.hash;

public class Leetcode_242 {
    private static final int MAX_COUNT = 26;

    public boolean isAnagram(String s, String t) {
        // 计数数组：下标 0~25 对应字母 a~z，值代表该字母出现的次数
        int[] charArray = new int[MAX_COUNT];

        // s 的每个字符 +1
        for (int index = 0; index < s.length(); index++) {
            charArray[s.charAt(index) - 'a']++;
        }

        // t 的每个字符 -1
        for (int index = 0; index < t.length(); index++) {
            charArray[t.charAt(index) - 'a']--;
        }

        // 全部归零说明 s、t 每个字符频次一致，即互为字母异位词
        for (int index = 0; index < MAX_COUNT; index++) {
            if (charArray[index] != 0) {
                return false;
            }
        }

        return true;
    }
}
