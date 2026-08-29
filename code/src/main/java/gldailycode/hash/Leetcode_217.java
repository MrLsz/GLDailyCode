package gldailycode.hash;

import java.util.HashSet;

public class Leetcode_217 {

    public boolean containsDuplicate(int[] nums) {
        if (nums == null || nums.length == 0) {
            return false;
        }

        HashSet<Integer> dataSet = new HashSet<>();
        for (int num : nums) {
            if (dataSet.contains(num)) {
                return true;
            }
            dataSet.add(num);
        }

        return false;
    }
}
