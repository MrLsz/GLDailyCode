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
