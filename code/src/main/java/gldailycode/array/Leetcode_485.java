package gldailycode.array;

public class Leetcode_485 {
    public int findMaxConsecutiveOnes(int[] nums) {
        int tempCount = 0;
        int maxCount = 0;
        for (int num : nums) {
            if (num == 1) {
                tempCount++;
                maxCount = Math.max(maxCount, tempCount);
            } else {
                maxCount = Math.max(maxCount, tempCount);
                tempCount = 0;
            }
        }

        return maxCount;
    }
}
