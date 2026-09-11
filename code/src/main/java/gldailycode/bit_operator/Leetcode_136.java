package gldailycode.bit_operator;

public class Leetcode_136 {
    public int singleNumber(int[] nums) {
        // 异或三性质：a ^ a = 0、a ^ 0 = a、满足交换律和结合律
        // 成对出现的元素异或后互相抵消为 0，最后只剩那个只出现一次的数
        int targetNum = 0;
        for (int index = 0; index < nums.length; index++) {
            targetNum ^= nums[index];
        }

        return targetNum;
    }
}
