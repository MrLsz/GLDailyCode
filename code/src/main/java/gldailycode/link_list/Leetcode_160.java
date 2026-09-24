package gldailycode.link_list;

import gldailycode.common.ListNode;

public class Leetcode_160 {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null;
        }

        // 1. 分别统计两条链表的长度
        int headALength = 0;
        ListNode node = headA;
        while (node != null) {
            headALength++;
            node = node.next;
        }

        int headBLength = 0;
        node = headB;
        while (node != null) {
            headBLength++;
            node = node.next;
        }

        // 2. 让较长的链表先走 |headALength - headBLength| 步，把两条链表的剩余长度对齐
        ListNode nodeA = headA;
        ListNode nodeB = headB;
        while (headALength > headBLength) {
            nodeA = nodeA.next;
            headALength--;
        }
        while (headALength < headBLength) {
            nodeB = nodeB.next;
            headBLength--;
        }

        // 3. 同步向后走，第一个相同的节点就是交点
        while (nodeA != null && nodeB != null) {
            if (nodeA == nodeB) {
                return nodeA;
            }
            nodeA = nodeA.next;
            nodeB = nodeB.next;
        }

        return null;
    }
}
