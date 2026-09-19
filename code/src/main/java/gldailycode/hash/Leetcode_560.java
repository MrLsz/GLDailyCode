package gldailycode.hash;

import java.util.HashMap;

public class Leetcode_560 {
    public int subarraySum(int[] nums, int k) {
        // 前缀和 -> 出现次数。初始放入 (0,1)：空前缀和为 0，出现 1 次
        HashMap<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);

        int resultCount = 0;
        int totalSum = 0;
        for (int index = 0; index < nums.length; index++) {
            // 累加到 nums[index] 为止的前缀和
            totalSum += nums[index];
            // 若之前出现过前缀和 totalSum - k，说明中间那段子数组的和恰好为 k
            resultCount += prefixCount.getOrDefault(totalSum - k, 0);

            // 记录当前前缀和的出现次数（先查后存，避免 k=0 时把空子数组算进去）
            prefixCount.put(totalSum, prefixCount.getOrDefault(totalSum, 0) + 1);
        }

        return resultCount;
    }
}
