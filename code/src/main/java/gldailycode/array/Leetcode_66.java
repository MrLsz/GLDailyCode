package gldailycode.array;

import java.util.ArrayDeque;
import java.util.Deque;

public class Leetcode_66 {
    public int[] plusOne(int[] digits) {
        if (digits == null || digits.length == 0) {
            return digits;
        }

        Deque<Integer> deque = new ArrayDeque<>();
        
        int flagValue = 1;
        for (int index = digits.length - 1; index >= 0; index--) {
            int tempValue = digits[index] + flagValue;
            deque.addFirst(tempValue % 10);
            flagValue = tempValue / 10;
        }

        if (flagValue != 0) {
            deque.addFirst(flagValue);
        }

        return deque.stream().mapToInt(Integer::intValue).toArray();
    }
}
