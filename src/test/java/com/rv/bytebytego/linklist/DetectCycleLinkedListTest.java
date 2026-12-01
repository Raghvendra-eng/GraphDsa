package com.rv.bytebytego.linklist;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DetectCycleLinkedListTest {
    DetectCycleLinkedList obj = new DetectCycleLinkedList();
    @Test
    void solve() {
        ListNode head = new ListNode(0);
        head.next = new ListNode(1);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(4);
        head.next.next.next.next.next = new ListNode(5);

        assertFalse(obj.solve(head));

        head.next.next.next.next.next.next = head.next.next;

        assertTrue(obj.solve(head));
    }
}