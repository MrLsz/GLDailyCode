package gldailycode.double_point;

public class Leetcode_125 {
    public boolean isPalindrome(String s) {
        int leftIndex = 0;
        int rightIndex = s.length() - 1;

        while (leftIndex < rightIndex) {
            // 跳过左指针遇到的非字母数字字符
            while (leftIndex < rightIndex && !isAlphanumeric(s.charAt(leftIndex))) {
                leftIndex++;
            }
            // 跳过右指针遇到的非字母数字字符
            while (leftIndex < rightIndex && !isAlphanumeric(s.charAt(rightIndex))) {
                rightIndex--;
            }

            // 统一转小写后比较，不等则不是回文
            if (Character.toLowerCase(s.charAt(leftIndex)) != Character.toLowerCase(s.charAt(rightIndex))) {
                return false;
            }
            leftIndex++;
            rightIndex--;
        }
        return true;
    }

    private boolean isAlphanumeric(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
    }
}
