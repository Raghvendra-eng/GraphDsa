package com.rv.bytebytego.linklist;

public class DetectCycleLinkedList {

    public boolean solve(ListNode head) {
        ListNode fast = head, slow = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow.equals(fast)) {
                return true;
            }
        }
        return false;
    }
}
