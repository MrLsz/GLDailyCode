package gldailycode.double_point;

public class Leetcode_392 {
    public boolean isSubsequence(String s, String t) {
        if (s == null || t == null) {
            return false;
        }

        if (s.length() > t.length()) {
            return false;
        }

        int sIndex = 0;
        int tIndex = 0;
        while(sIndex < s.length() && tIndex < t.length()) {
            if (s.charAt(sIndex) == t.charAt(tIndex)) {
                sIndex++;
                tIndex++;
            } else {
                tIndex++;
            }
        }

        return sIndex == s.length();
    }
}
