package gldailycode.double_point;

public class Leetcode_75 {
    public void sortColors(int[] nums) {
        // leftIndex：0 区的右边界，[0, leftIndex) 已排好 0
        int leftIndex = 0;
        // rightIndex：2 区的左边界，(rightIndex, len-1] 已排好 2
        int rightIndex = nums.length - 1;
        // currentIndex：当前扫描位置，[leftIndex, currentIndex) 之间都是 1
        int currentIndex = 0;

        while (currentIndex <= rightIndex) {
            if (nums[currentIndex] == 0) {
                swap(nums, leftIndex, currentIndex);
                leftIndex++;
                // 换到左边来的一定是 1（2 早被换到右边），可安全前进
                currentIndex++;
            } else if (nums[currentIndex] == 2) {
                swap(nums, currentIndex, rightIndex);
                // 换过来的元素还没检查，currentIndex 不前进
                rightIndex--;
            } else {
                // 1 落在中间区间，直接前进
                currentIndex++;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int tempValue = nums[i];
        nums[i] = nums[j];
        nums[j] = tempValue;
    }
}
