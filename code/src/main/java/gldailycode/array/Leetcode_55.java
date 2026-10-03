package gldailycode.array;

public class Leetcode_55 {
    public boolean canJump(int[] nums) {
        if (nums == null || nums.length == 0) {
            return true;
        }

        int maxIndex = nums[0];
        for (int index = 0; index < nums.length; index++) {
            if (index > maxIndex) {
                return false;
            }

            if (index + nums[index] > maxIndex) {
                maxIndex = index + nums[index];
            }
        }

        return true;
    }
}
