package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_216 {
    private static final int MAX_NUMBER = 9;

    private List<List<Integer>> resultList = new ArrayList<>();
    public List<List<Integer>> combinationSum3(int k, int n) {
        backtrack(k, n, 1, 0, new ArrayList<>());
        return resultList;
    }

    private void backtrack(int k, int n, int step, int curNum, List<Integer> pathList) {
        if (pathList.size() == k && curNum == n) {
            resultList.add(new ArrayList<>(pathList));
            return;
        }

        for (int index = step; index <= MAX_NUMBER; index++) {
            curNum += index;
            pathList.add(index);
            backtrack(k, n, index + 1, curNum, pathList);

            curNum -= index;
            pathList.remove(pathList.size() - 1);
        }
    }
}
