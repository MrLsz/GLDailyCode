package gldailycode.stack;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

public class Leetcode_150 {
    public int evalRPN(String[] tokens) {
        if (tokens == null || tokens.length == 0) {
            return 0;
        }

        HashSet<String> hashSet = new HashSet<>();
        Collections.addAll(hashSet, "+", "-", "*", "/");

        Deque<Integer> stack = new ArrayDeque<>();
        for (String tempString : tokens) {
            if (!hashSet.contains(tempString)) {
                stack.push(Integer.valueOf(tempString));
                continue;
            }

              if (stack.size() <= 1) {
                    return 0;
                }
            int firstValue = stack.pop();
            int secondvalue = stack.pop();
            if (tempString.equals("+")) {
              

                stack.push(firstValue + secondvalue);
            } else if (tempString.equals("-")) {
                if (stack.size() <= 1) {
                    return 0;
                }
                stack.push(secondvalue - firstValue);
            } else if (tempString.equals("*")) {
                if (stack.size() <= 1) {
                    return 0;
                }
                stack.push(firstValue * secondvalue);
            } else if (tempString.equals("/")) {
                if (stack.size() <= 1) {
                    return 0;
                }
                stack.push(secondvalue / firstValue);
            } else {
                
            }
        }

        if (stack.isEmpty()) {
            return 0;
        } else {
            return stack.pop();
        }
    }


}
