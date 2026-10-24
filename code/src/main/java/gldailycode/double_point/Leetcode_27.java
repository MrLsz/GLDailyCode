package gldailycode.double_point;

public class Leetcode_27 {
    public int removeElement(int[] nums, int val) {

        int targetIndex = 0;
        for (int index = 0; index < nums.length; index++) {
            if (nums[index] != val) {
                nums[targetIndex] = nums[index];
                targetIndex++;
            }
        }

        return targetIndex;
    }
}
