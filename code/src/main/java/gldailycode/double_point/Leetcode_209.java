package gldailycode.double_point;

public class Leetcode_209 {
    public int minSubArrayLen(int target, int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        // 滑动窗口 [slowIndex, fastIndex)：左闭右开，窗口和 = currentSum
        // 初始只含 nums[0]，故 fastIndex = 1
        int slowIndex = 0;
        int fastIndex = 1;
        int currentSum = nums[0];

        int resultValue = Integer.MAX_VALUE;
        // 主循环：窗口和不足 target 就右扩，满足 target 就记录长度并左收
        while (fastIndex < nums.length && slowIndex < nums.length) {
            if (currentSum < target) {
                currentSum += nums[fastIndex];
                fastIndex++;
            } else {
                resultValue = Math.min(resultValue, fastIndex - slowIndex);
                currentSum -= nums[slowIndex];
                slowIndex++;
            }
        }

        // 右边界到末尾后，窗口和仍可能 >= target，继续收缩左边界找更短
        while (currentSum >= target && slowIndex < nums.length) {
            resultValue = Math.min(resultValue, fastIndex - slowIndex);
            currentSum -= nums[slowIndex];
            slowIndex++;
        }

        return resultValue == Integer.MAX_VALUE ? 0 : resultValue;
    }
}
