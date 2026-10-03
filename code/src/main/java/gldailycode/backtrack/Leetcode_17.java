package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_17 {
    private List<String> resultList = new ArrayList<>();

    public List<String> letterCombinations(String digits) {
        if (digits == null || digits.isEmpty()) {
            return resultList;
        }

       String[] dataArray = new String[]{
        "",
        "",
        "abc",
        "def",
        "ghi",
        "jkl",
        "mno",
        "pqrs",
        "tuv",
        "wxyz"
       };

       backtrack(dataArray, 0, digits, new StringBuilder());
       return resultList;
    }

    private void backtrack(String[] dataArray, int step, String digits, StringBuilder pathBuilder) {
        if (pathBuilder.length() == digits.length()) {
            resultList.add(pathBuilder.toString());
            return;
        }


        int number = digits.charAt(step) - '0';
        String tempString = dataArray[number];


        for (int index = 0; index < tempString.length(); index++) {
            pathBuilder.append(tempString.charAt(index));
            backtrack(dataArray, step + 1, digits, pathBuilder);
            pathBuilder.deleteCharAt(pathBuilder.length() - 1);
         }
    }
}
