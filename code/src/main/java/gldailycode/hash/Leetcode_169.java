package gldailycode.hash;

import java.util.HashMap;

public class Leetcode_169 {
    
    public int majorityElement(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }

        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for (int index = 0; index < nums.length; index++) {
            Integer count = hashMap.getOrDefault(nums[index], 0) + 1;
            hashMap.put(nums[index], count);
            if(count > nums.length / 2) {
                return nums[index];
            }
        }

        return -1;
    }
}
