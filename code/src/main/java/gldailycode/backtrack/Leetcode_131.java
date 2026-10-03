package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_131 {
    private List<List<String>> resultList = new ArrayList<>();

    public List<List<String>> partition(String s) {
        backtrack(s, 0, new ArrayList<>(), new StringBuilder());
        return resultList;
    }

    private void backtrack(String s, int startIndex, List<String> pathList, StringBuilder stringBuilder) {
        if (startIndex == s.length()) {
            resultList.add(new ArrayList<>(pathList));
            return;
        }

        for (int index = startIndex; index < s.length(); index++) {
            stringBuilder.append(s.charAt(index));
            if (checkString(stringBuilder)) {
                pathList.add(stringBuilder.toString());
                backtrack(s, index + 1, pathList, new StringBuilder());
                pathList.remove(pathList.size() - 1);
            }
        }
     }

    private boolean checkString(StringBuilder stringBuilder) {
        if (stringBuilder == null || stringBuilder.isEmpty()) {
            return false;
        }

        int beginIndex = 0;
        int endIndex = stringBuilder.length() - 1;
        while (beginIndex < endIndex) {
            if (stringBuilder.charAt(beginIndex) != stringBuilder.charAt(endIndex)) {
                return false;
            }

            beginIndex++;
            endIndex--;
        }

        return true;
    }
}
