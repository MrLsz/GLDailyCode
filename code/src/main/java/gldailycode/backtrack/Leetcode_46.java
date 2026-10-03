package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_46 {
    private List<List<Integer>> resultList = new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {
        if (nums == null) {
            return resultList;
        }

        backtrack(nums, new int[nums.length], new ArrayList<>());
        return resultList;
    }

    private void backtrack(int[] nums, int[] usedFlags, List<Integer> pathList) {
        if (pathList.size() == nums.length) {
            resultList.add(new ArrayList<>(pathList));
            return;
        }

        for (int index = 0; index < nums.length; index++) {
            if (usedFlags[index] == 1) {
                continue;
            }
            pathList.add(nums[index]);
            usedFlags[index] = 1;
            backtrack(nums, usedFlags, pathList);

            pathList.remove(pathList.size() - 1);
            usedFlags[index] = 0;
        }
    }
}
