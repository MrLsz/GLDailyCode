package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Leetcode_90 {
    List<List<Integer>> resultList = new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        backtrack(nums, 0, new ArrayList<>());
        return resultList;
    }

    public void backtrack(int[] nums, int stepIndex, List<Integer> pathList) {
        resultList.add(new ArrayList<>(pathList));

        Set<Integer> dataSet = new HashSet<>();
        for (int index = stepIndex; index < nums.length; index++) {
            if (dataSet.contains(nums[index])) {
                continue;
            }

            pathList.add(nums[index]);
            dataSet.add(nums[index]);
            backtrack(nums, index + 1, pathList);
            pathList.remove(pathList.size() - 1);
        }
    }
}
