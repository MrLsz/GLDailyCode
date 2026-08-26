package gldailycode.link_list;

import gldailycode.common.ListNode;

public class Leetcode_2 {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        StringBuilder firstStringBuilder = new StringBuilder();
        StringBuilder secondStringBuilder = new StringBuilder();

        ListNode node1 = l1;
        ListNode node2 = l2;
        while(node1 != null || node2 != null) {
            if (node1 != null) {
                firstStringBuilder.append(node1.val);
                node1 = node1.next;
            } else {
                firstStringBuilder.append('0');
            }

            if (node2 != null) {
                secondStringBuilder.append(node2.val);
                node2 = node2.next;
            } else {
                secondStringBuilder.append('0');
            }
        }

        int remainedValue = 0;
        ListNode headNode = new ListNode(0);
        ListNode node = headNode;

        for (int index = 0; index < firstStringBuilder.length(); index++) {
            int num1 = firstStringBuilder.charAt(index) - '0';
            int num2 = secondStringBuilder.charAt(index) - '0';
            int totalCount = (num1 + num2 + remainedValue);
            remainedValue = totalCount / 10;
            ListNode tempNode = new ListNode(totalCount % 10);
            node.next = tempNode;
            node = node.next;
        }

        if (remainedValue > 0) {
            ListNode tempNode = new ListNode(remainedValue);
            node.next = tempNode;
            node = node.next;
        }

        return headNode.next;
    }
}
