package gldailycode.link_list;

import gldailycode.common.ListNode;

public class Leetcode_148 {
     public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode fastNode = head.next;
        ListNode slowNode = head;
        while (fastNode != null && fastNode.next != null) {
            slowNode = slowNode.next;
            fastNode = fastNode.next.next;
        }

        ListNode midNode = slowNode.next;
        slowNode.next = null;

        ListNode leftNode = sortList(head);
        ListNode rightNode = sortList(midNode);

        return merge(leftNode, rightNode);
    }

    public ListNode merge(ListNode leftNode, ListNode rightNode) {
        ListNode headNode = new ListNode();
        ListNode curNode = headNode;
        while (leftNode != null && rightNode != null) {
            if (leftNode.val <= rightNode.val) {
                curNode.next = leftNode;
                leftNode = leftNode.next;
            } else {
                curNode.next = rightNode;
                rightNode = rightNode.next;
            }

            curNode = curNode.next;
        }

        curNode.next = (leftNode != null) ? leftNode : rightNode;
        return headNode.next;
    }
}
