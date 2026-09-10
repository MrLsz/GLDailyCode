package gldailycode.bit_operator;

public class Leetcode_136 {
    public int singleNumber(int[] nums) {
        int targetNum = 0;
        for (int index = 0; index < nums.length; index++) {
            targetNum ^= nums[index];
        }

        return targetNum;
    }
}
