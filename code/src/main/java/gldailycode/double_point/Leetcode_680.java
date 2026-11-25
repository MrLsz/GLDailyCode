package gldailycode.double_point;

public class Leetcode_680 {
    public boolean validPalindrome(String s) {
        return dfs(s, 0, s.length() - 1, 1);
    }

    public boolean dfs(String str, int left, int right, int k) {
        while (left < right && str.charAt(left) == str.charAt(right)) {
            left++;
            right--;
        }

        if (left >= right) {
            return true;
        }

        if (k == 0) {
            return false;
        }

        return dfs(str, left + 1, right, k -1) || dfs(str, left, right - 1, k - 1);
    }
}
