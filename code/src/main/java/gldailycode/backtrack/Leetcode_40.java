package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Leetcode_40 {
    private List<List<Integer>> resultList = new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        if (candidates == null || candidates.length == 0) {
            return resultList;
        }

        Arrays.sort(candidates);
        backtrack(candidates, 0, 0, target, new ArrayList<>());
        return resultList;
    }

    private void backtrack(int[] candidates, int step, int curSum, int target, List<Integer> pathList) {
        if (curSum == target) {
            resultList.add(new ArrayList<>(pathList));
            return;
        }

        if (curSum > target) {
            return;
        }

        HashSet<Integer> hashSet = new HashSet<>();
        for (int index = step; index < candidates.length; index++) {
            if (hashSet.contains(candidates[index])) {
                continue;
            }

            hashSet.add(candidates[index]);
            pathList.add(candidates[index]);
            backtrack(candidates, index + 1, curSum + candidates[index], target, pathList);
            pathList.remove(pathList.size() - 1);
        }
    }
}
