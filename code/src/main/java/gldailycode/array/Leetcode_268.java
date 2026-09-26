package gldailycode.array;

public class Leetcode_268 {
    public int missingNumber(int[] nums) {
        int totalIndexSum = 0;
        int totalNumSum = 0;
        for (int index = 0; index < nums.length; index++) {
            totalIndexSum += index;
            totalNumSum += nums[index];
        }

        totalIndexSum += nums.length;
        return totalIndexSum - totalNumSum;
    }
}
