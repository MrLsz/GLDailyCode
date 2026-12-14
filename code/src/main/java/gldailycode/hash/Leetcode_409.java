package gldailycode.hash;

public class Leetcode_409 {
    public int longestPalindrome(String s) {
        int[] count = new int[128];
        for (char c : s.toCharArray()) {
            count[c]++;
        }

        int length = 0;
        for (int cnt : count) {
            length += cnt / 2 * 2;
        }

        if (length < s.length()) {
            length++;
        }
        return length;
    }
}
