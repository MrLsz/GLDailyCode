package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_77 {
    private List<List<Integer>> resultList = new ArrayList<>();

    public List<List<Integer>> combine(int n, int k) {
        recursion(n, k, 1, new ArrayList<>());
        return resultList;
    }

    private void recursion(int n, int k, int step, List<Integer> pathList) {
        if (pathList.size() == k) {
            resultList.add(new ArrayList<>(pathList));
            return;
        }

        for (int index = step; index <= n; index++) {
            pathList.add(index);
            recursion(n, k, index + 1, pathList);
            pathList.remove(pathList.size() - 1);
        }
    }
}
