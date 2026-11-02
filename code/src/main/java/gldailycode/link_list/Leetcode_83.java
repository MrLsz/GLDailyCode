package gldailycode.link_list;

import gldailycode.common.ListNode;

public class Leetcode_83 {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode currentNode = head;
        while(currentNode != null) {
           while(currentNode.next != null && currentNode.next.val == currentNode.val) {
                 currentNode.next = currentNode.next.next;
            }

            currentNode = currentNode.next;
        }
        
        return head;
    }
}
