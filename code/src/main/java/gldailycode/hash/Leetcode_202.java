package gldailycode.hash;

import java.util.HashSet;
import java.util.Set;

public class Leetcode_202 {
    public boolean isHappy(int n) {
        Set<Integer> dataSet = new HashSet<>();

        int num = n;
        while (true) {
            num = calculate(num);
            if (num == 1) {
                return true;
            }

            if (dataSet.contains(num)) {
                return false;
            }

            dataSet.add(num);
        }
    }

    public int calculate(int num) {
        int resultNum = 0;
        while (num != 0) {
            int temp = num % 10;
            num = num / 10;

            resultNum += temp * temp;
        }

        return resultNum;
    }
}
