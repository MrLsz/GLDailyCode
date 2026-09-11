package gldailycode.double_point;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.ListNode;

public class Leetcode_234 {
    public boolean isPalindrome(ListNode head) {
        if (head == null) {
            return false;
        }

        // 1. 链表不能随机访问，先把所有节点值抄进 List，转成可按下标读的数组形式
        List<Integer> dataList = new ArrayList<>();
        ListNode node = head;
        while (node != null) {
            dataList.add(node.val);
            node = node.next;
        }

        // 2. 首尾双指针相向扫描，比较两端是否相等
        int beginIndex = 0;
        int endIndex = dataList.size() - 1;
        while (beginIndex < endIndex) {
            if (dataList.get(beginIndex).equals(dataList.get(endIndex))) {
                beginIndex++;
                endIndex--;
            } else {
                return false;
            }
        }

        return true;
    }
}
