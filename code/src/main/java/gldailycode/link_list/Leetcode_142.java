package gldailycode.link_list;

import gldailycode.common.ListNode;

public class Leetcode_142 {
    public ListNode detectCycle(ListNode head) {
        ListNode fastNode = head;
        ListNode slowNode = head;
        boolean isFind = false;
        while (fastNode != null && fastNode.next != null) {
            fastNode = fastNode.next.next;
            slowNode = slowNode.next;

            if (fastNode == slowNode) {
                isFind = true;
                break;
            }
        }

        if (!isFind) {
            return null;
        }

        ListNode findNode = head;
        while (findNode != fastNode) {
            findNode = findNode.next;
            fastNode = fastNode.next;
        }

        return findNode;

    }
}
