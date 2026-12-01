package com.rv.bytebytego.linklist;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MidpointListTest {

    MidpointList obj = new MidpointList();

    @Test
    void solve() {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        assertEquals(head.next.next, obj.solve(head));
        head.next.next.next.next = new ListNode(5);
        assertEquals(head.next.next, obj.solve(head));
    }
}