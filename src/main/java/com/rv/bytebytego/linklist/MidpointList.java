package com.rv.bytebytego.linklist;

public class MidpointList {

    public ListNode solve(ListNode head) {
        ListNode fast = head, slow = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
