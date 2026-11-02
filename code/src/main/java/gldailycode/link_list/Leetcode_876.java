package gldailycode.link_list;

import gldailycode.common.ListNode;

public class Leetcode_876 {
    public ListNode middleNode(ListNode head) {
        if (head == null) {
            return null;
        }

        ListNode fastNode = head;
        ListNode slowNode = head;
        while(fastNode != null && fastNode.next != null) {
            fastNode = fastNode.next.next;
            slowNode = slowNode.next;
        }

        return slowNode;
    }
}
