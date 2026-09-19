package gldailycode.stack;

import java.util.LinkedList;

public class Leetcode_682 {
    public int calPoints(String[] operations) {
        if (operations == null || operations.length == 0) {
            return 0;
        }

        // 用 LinkedList 当栈，栈中保存每一轮的「有效得分」
        LinkedList<Integer> scoreStack = new LinkedList<>();
        for (String operation : operations) {
            if (operation.equals("C")) {
                // 前一次得分无效，直接移除栈顶
                scoreStack.pop();
            } else if (operation.equals("D")) {
                // 本轮得分 = 前一次得分的两倍
                int topValue = scoreStack.peek();
                scoreStack.push(topValue * 2);
            } else if (operation.equals("+")) {
                // 本轮得分 = 前两次得分之和：先弹出栈顶，peek 第二项，再依次压回
                int topValue = scoreStack.pop();
                int secondValue = scoreStack.peek();
                scoreStack.push(topValue);
                scoreStack.push(topValue + secondValue);
            } else {
                // 数字：本轮得分就是该整数
                scoreStack.push(Integer.parseInt(operation));
            }
        }

        // 累加栈中所有得分
        int totalScore = 0;
        while (!scoreStack.isEmpty()) {
            totalScore += scoreStack.pop();
        }

        return totalScore;
    }
}
