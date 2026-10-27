package gldailycode.bit_operator;

import java.util.HashMap;
import java.util.HashSet;

public class Leetcode_260 {
// 输入：nums = [1,2,1,3,2,5]
// 输出：[3,5]
// 解释：[5, 3] 也是有效的答案。
    public int[] singleNumber(int[] nums) {
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }

        int diff = xor & (-xor);

        int x = 0; 
        int y = 0;
        for (int num : nums) {
            if ((num & diff) == 0) {
                 x ^= num;
             } else {
                y ^= num;
            }
        }

        return new int[]{x, y};
    }
}
