package gldailycode.bit_operator;

public class Leetcode_338 {
    public int[] countBits(int n) {
        int[] bits = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            bits[i] = countOnes(i);
        }
        return bits;
    }

    // 统计 x 二进制中 1 的个数：x & (x - 1) 每次消掉最低位的一个 1
    private int countOnes(int x) {
        int ones = 0;
        while (x > 0) {
            x = x & (x - 1);
            ones++;
        }
        return ones;
    }
}
