package com.rv.bytebytego.linklist;

import java.util.List;

public class ListIntersection {
    public ListNode solve(ListNode a, ListNode b) {
        ListNode ptrA = a, ptrB = b;

        while (!ptrA.equals(ptrB)) {
            ptrA = ptrA.next;
            ptrB = ptrB.next;

            if (ptrA == null && ptrB == null) return null;

            if (ptrA == null)
                ptrA = b;

            if (ptrB == null)
                ptrB = a;
        }
        return ptrA;
    }
}
