package gldailycode.hash;

import java.util.HashSet;
import java.util.Set;

public class Leetcode_349 {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> hashSet = new HashSet<>();
        for (int index = 0; index < nums1.length; index++) {
            hashSet.add(nums1[index]);
        }

        Set<Integer> resultSet = new HashSet<>();
        for (int index = 0; index < nums2.length; index++){
            if (hashSet.contains(nums2[index])) {
                resultSet.add(nums2[index]);
            }
        }  
        
        return resultSet.stream().mapToInt(Integer::intValue).toArray();
    } 
}
