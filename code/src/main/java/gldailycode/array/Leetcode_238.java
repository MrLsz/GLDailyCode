package gldailycode.array;

public class Leetcode_238 {
    public int[] productExceptSelf(int[] nums) {
        int[] resultArray = new int[nums.length];

        resultArray[0] = 1;
        for (int index = 1; index < nums.length; index++) {
            resultArray[index] = resultArray[index - 1] * nums[index - 1];
        }

        int rightValue = 1;
        for (int index = nums.length - 1; index >= 0; index--) {
            resultArray[index] = resultArray[index] * rightValue;
            rightValue = rightValue * nums[index];
        }

        return resultArray;
    }
}
