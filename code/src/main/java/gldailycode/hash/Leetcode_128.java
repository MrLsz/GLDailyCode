package gldailycode.hash;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Leetcode_128 {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int resultValue = 1;
        Set<Integer> hashSet = new HashSet<>();
        for (int index = 0; index < nums.length; index++) {
            hashSet.add(nums[index]);
        }
        
        for (int tempNumber : hashSet) {
            if (hashSet.contains(tempNumber - 1)) {
                continue;
            }

            int maxValue = 1;
            while(hashSet.contains(tempNumber + 1)) {
                tempNumber += 1;
                maxValue += 1;
                resultValue = Math.max(maxValue, resultValue);
            }
        }

        return resultValue;
    }
}
