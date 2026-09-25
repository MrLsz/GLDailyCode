package gldailycode.binary_search;

public class Leetcode_69 {
    public int mySqrt(int x) {
        long left = 0;
        long right = x;

        while (left <= right) {
            long mid = left + (right - left) / 2;
            long square = mid * mid;

            if (square == x) {
                return (int) mid;
            }

            if (square < x) {
                // 当前平方偏小，且下一个整数的平方已超过 x，说明 mid 就是答案
                if ((mid + 1) * (mid + 1) > x) {
                    return (int) mid;
                }
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        // 防御性返回：x=0 时在循环内返回 0，正常逻辑不会走到这里
        return -1;
    }
}
