package com.rv.bytebytego.linklist;



import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ListIntersectionTest {
    ListIntersection obj = new ListIntersection();
    @Test
    public void test1(){
        ListNode common = new ListNode(8);
        common.next = new ListNode(7);
        common.next.next = new ListNode(1);

        ListNode a = new ListNode(1);
        a.next = new ListNode(3);
        a.next.next = new ListNode(4);
        a.next.next.next = common;

        ListNode b = new ListNode(6);
        b.next = new ListNode(4);
        b.next.next = common;

        assertTrue(common.equals(obj.solve(a, b)));
    }
}