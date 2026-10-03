package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_22 {

    private List<String> resultList = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        recursion(new StringBuilder(), n, 0, 0);
        return resultList;
    }

    public void recursion(StringBuilder pathStringBuilder, int n, int leftCount, int rightCount) {
        if (pathStringBuilder.length() == n * 2) {
            resultList.add(pathStringBuilder.toString());
            return;
        }

        if (leftCount < n) {
            pathStringBuilder.append('(');
            recursion(pathStringBuilder, n, leftCount + 1, rightCount);
            pathStringBuilder.deleteCharAt(pathStringBuilder.length() - 1);
        }

        if (rightCount < leftCount) {
            pathStringBuilder.append(')');
            recursion(pathStringBuilder, n, leftCount, rightCount + 1);
            pathStringBuilder.deleteCharAt(pathStringBuilder.length() - 1);
        }
    }
}
