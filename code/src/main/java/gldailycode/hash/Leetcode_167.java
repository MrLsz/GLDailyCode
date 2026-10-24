package gldailycode.hash;

import java.util.HashMap;
import java.util.Map;

public class Leetcode_167 {
    public int[] twoSum(int[] numbers, int target) {
        int leftIndex = 0;
        int rightIndex = numbers.length - 1;
        while (leftIndex < rightIndex) {
            int totalCount = numbers[leftIndex] + numbers[rightIndex];
            if (totalCount == target) {
                return new int[]{leftIndex + 1, rightIndex + 1};
            } else if (totalCount > target) {
                rightIndex--;
            } else {
                leftIndex++;
            }
        }

        return null;
    }
}
