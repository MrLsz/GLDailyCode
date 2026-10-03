package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Leetcode_47 {
    private List<List<Integer>> resultList = new ArrayList<>();

    public List<List<Integer>> permuteUnique(int[] nums) {
        if (nums == null || nums.length == 0) {
            return resultList;
        }

        Arrays.sort(nums);
        backtrack(nums, new int[nums.length], new ArrayList<>());
        return resultList;
    }

    public void backtrack(int[] nums, int[] usedFlags, List<Integer> pathList) {
        if (pathList.size() == nums.length) {
            resultList.add(new ArrayList<>(pathList));
            return;
        }

        HashSet<Integer> usedSet = new HashSet<>();
        for (int index = 0; index < nums.length; index++) {
            if (usedFlags[index] == 1 || usedSet.contains(nums[index])) {
                continue;
            }

            usedSet.add(nums[index]);
            pathList.add(nums[index]);
            usedFlags[index] = 1;

            backtrack(nums, usedFlags, pathList);

            pathList.remove(pathList.size() - 1);
            usedFlags[index] = 0;
        }
    }
}
