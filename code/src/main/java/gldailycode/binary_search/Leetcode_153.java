package gldailycode.binary_search;

public class Leetcode_153 {
    // 例：[4,5,6,7,0,1,2]，旋转后 = 大值段 + 小值段，最小值是小值段的第一个元素
    public int findMin(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }

        int leftIndex = 0;
        int rightIndex = nums.length - 1;
        // 循环不变量：最小值始终落在闭区间 [leftIndex, rightIndex] 内
        // leftIndex == rightIndex 时区间收敛到唯一元素，它就是答案，故用 < 而非 <=
        while (leftIndex < rightIndex) {
            int midIndex = leftIndex + (rightIndex - leftIndex) / 2;
            if (nums[midIndex] < nums[rightIndex]) {
                // mid 落在小值段：最小值在 mid 左边（含 mid），mid 本身可能就是最小值，不能跳过
                rightIndex = midIndex;
            } else {
                // mid 落在大值段：最小值一定在 mid 右边
                leftIndex = midIndex + 1;
            }
        }

        return nums[leftIndex];
    }
}
