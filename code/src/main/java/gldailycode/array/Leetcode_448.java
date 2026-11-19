package gldailycode.array;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_448 {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> resultList = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return resultList;
        }

        for (int num : nums) {
            int index = Math.abs(num) - 1;
            if (nums[index] > 0) {
                nums[index] = -nums[index];
            }
        }

        for (int index = 0; index < nums.length; index++) {
            if (nums[index] > 0) {
                resultList.add(index + 1);
            }
        }

        return resultList;
    }
}
