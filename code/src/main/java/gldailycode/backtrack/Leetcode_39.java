package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_39 {
    private List<List<Integer>> resultList = new ArrayList<>();
    
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        if (candidates == null || candidates.length == 0) {
            return resultList;
        }

        backtrack(candidates, target, 0, 0, new ArrayList<>());
        return resultList;
    }

    private void backtrack(int[] candidates, int target, int step, int curSum, List<Integer> pathList) {
        if (curSum == target) {
            resultList.add(new ArrayList<>(pathList));
            return;
        }

        if (curSum > target) {
            return;
        }

        for (int index = step; index < candidates.length; index++) {
            curSum = curSum + candidates[index];
            pathList.add(candidates[index]);

            backtrack(candidates, target, index, curSum, pathList);
            pathList.remove(pathList.size() - 1);
            curSum = curSum - candidates[index];
        }
    }
}