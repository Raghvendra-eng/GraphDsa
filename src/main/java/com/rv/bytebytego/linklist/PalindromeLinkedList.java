package com.rv.bytebytego.linklist;

public class PalindromeLinkedList {

    public boolean solve(ListNode head) {

        ListNode copyListHead = copyReverseList(head);

        ListNode ptr1, ptr2;

        for (ptr1 = head, ptr2 = copyListHead; ptr1 != null && ptr2 != null; ptr1 = ptr1.next, ptr2 = ptr2.next) {
            if (ptr1.val != ptr2.val) return false;
        }

        if (ptr1 != null || ptr2 != null) return false;
        return true;
    }

    private ListNode copyReverseList(ListNode head) {
        ListNode ptr = head, prev = null;
        while (ptr != null) {
            ListNode node = new ListNode(ptr.val);
            node.next = prev;
            prev = node;
            ptr = ptr.next;
        }
        return prev;
    }
}
