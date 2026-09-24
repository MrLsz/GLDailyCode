package gldailycode.link_list;

import gldailycode.common.ListNode;

public class Leetcode_19 {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // 虚拟头节点：统一处理「删除头节点」的情况（倒数第 length 个）
        ListNode dummyHead = new ListNode();
        dummyHead.next = head;

        // 第一遍：统计链表长度
        int length = 0;
        ListNode node = head;
        while (node != null) {
            length++;
            node = node.next;
        }

        // 第二遍：从虚拟头出发，走 length - n 步到「待删除节点的前驱」
        node = dummyHead;
        int steps = length - n;
        while (steps > 0) {
            node = node.next;
            steps--;
        }

        // 跳过待删除节点
        node.next = node.next.next;

        return dummyHead.next;
    }
}
