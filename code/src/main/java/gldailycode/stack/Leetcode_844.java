package gldailycode.stack;

public class Leetcode_844 {
    public boolean backspaceCompare(String s, String t) {
        return convertString(s).equals(convertString(t));
    }

    public String convertString(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int index = 0; index < str.length(); index++) {
            if (str.charAt(index) != '#') {
                stringBuilder.append(str.charAt(index));
            } else {
                if (!stringBuilder.isEmpty()) {
                    stringBuilder.deleteCharAt(stringBuilder.length() - 1);
                }
            }
        }

        return stringBuilder.toString();
    }
}
