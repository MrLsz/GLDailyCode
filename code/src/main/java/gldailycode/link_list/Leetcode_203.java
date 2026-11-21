package gldailycode.link_list;

import gldailycode.common.ListNode;

public class Leetcode_203 {
    public ListNode removeElements(ListNode head, int val) {
        if (head == null) {
            return null;
        }

        ListNode newHeadNode = new ListNode();
        newHeadNode.next = head;

        ListNode curNode = newHeadNode;
        while (curNode != null && curNode.next != null) {
            if (curNode.next.val == val) {
                curNode.next = curNode.next.next;
            } else {
                curNode = curNode.next;
            }
        }

        return newHeadNode.next;
    }
}
