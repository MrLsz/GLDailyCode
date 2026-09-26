package gldailycode.bit_operator;

public class Leetcode_191 {
    public int hammingWeight(int n) {
        int count = 0;
        // n & (n - 1) 每次消掉最低位的一个 1，消到 0 为止，次数即 1 的个数
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }
}
