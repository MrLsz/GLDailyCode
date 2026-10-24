package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Leetcode_491 {
    // nums = [4,6,7,7]
    // 输出：[[4,6],[4,6,7],[4,6,7,7],[4,7],[4,7,7],[6,7],[6,7,7],[7,7]]
    private List<List<Integer>> resultList = new ArrayList<>();
    public List<List<Integer>> findSubsequences(int[] nums) {
        backtrack(nums, 0, new ArrayList<>());
        return resultList;
    }

    private void backtrack(int[] nums, int step, List<Integer> pathList) {
        if (pathList.size() > 1) {
            resultList.add(new ArrayList<>(pathList));
        }

        Set<Integer> usedNumSet = new HashSet<>();
        for (int index = step; index < nums.length; index++) {
            if (usedNumSet.contains(nums[index]) || (!pathList.isEmpty() && pathList.get(pathList.size() - 1) > nums[index])) {
                continue;
            }

            pathList.add(nums[index]);
            usedNumSet.add(nums[index]);
            backtrack(nums, index + 1, pathList);
            pathList.remove(pathList.size() - 1);
        }
    }
}
