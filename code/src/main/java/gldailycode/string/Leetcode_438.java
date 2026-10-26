package gldailycode.string;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_438 {
    public List<Integer> findAnagrams(String s, String p) {
        if (s == null || s.isEmpty() || p == null || p.isEmpty() || s.length() < p.length()) {
            return new ArrayList<>();
        }

        List<Integer> resultList = new ArrayList<>();
        int beginIndex = 0;
        StringBuilder stringBuilder = new StringBuilder();
        for (int index = 0; index < p.length() - 1; index++) {
            stringBuilder.append(s.charAt(index));
        }

        for (int index = p.length() - 1; index < s.length(); index++) {
            stringBuilder.deleteCharAt(0);
            stringBuilder.append(index);
            if (judgeString(stringBuilder, p)) {
                resultList.add(index);
            }
        }
    }

    private boolean judgeString(StringBuilder stringBuilder, String p) {
        return false;
    }
}
