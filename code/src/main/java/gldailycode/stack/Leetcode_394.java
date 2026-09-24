package gldailycode.stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class Leetcode_394 {
    public String decodeString(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }

        // 用栈存字符：遇到 ']' 时弹出括号内字符、解析重复次数，再把展开后的字符压回
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : s.toCharArray()) {
            if (ch != ']') {
                stack.addLast(ch);
                continue;
            }

            // 弹出 '[' 到 ']' 之间的字符，反转后得到括号内的子串
            StringBuilder subString = new StringBuilder();
            while (stack.peekLast() != '[') {
                subString.append(stack.pollLast());
            }
            subString.reverse();
            stack.pollLast(); // 弹出 '['

            // 解析重复次数（可能有多位数字），从个位到高位累加
            int repeatValue = 0;
            int repeatBase = 1;
            while (!stack.isEmpty() && stack.peekLast() >= '0' && stack.peekLast() <= '9') {
                repeatValue += (stack.pollLast() - '0') * repeatBase;
                repeatBase *= 10;
            }

            // 把子串重复 repeatValue 次压回栈
            for (int i = 0; i < repeatValue; i++) {
                for (int j = 0; j < subString.length(); j++) {
                    stack.addLast(subString.charAt(j));
                }
            }
        }

        // 栈中剩下的字符按顺序拼成最终结果
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pollFirst());
        }

        return result.toString();
    }
}
