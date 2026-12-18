package com.rv.bytebytego.priorityqueue;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CombineSortedLinkedListTest {

    CombineSortedLinkedList obj = new CombineSortedLinkedList();

    @Test
    void solve() {
        CombineSortedLinkedList.LinkedList l1 = new CombineSortedLinkedList.LinkedList(1);
        l1.next = new CombineSortedLinkedList.LinkedList(2);
        l1.next.next = new CombineSortedLinkedList.LinkedList(5);

        CombineSortedLinkedList.LinkedList l2 = new CombineSortedLinkedList.LinkedList(2);
        l2.next = new CombineSortedLinkedList.LinkedList(2);
        l2.next.next = new CombineSortedLinkedList.LinkedList(2);

        CombineSortedLinkedList.LinkedList l3 = new CombineSortedLinkedList.LinkedList(3);
        l3.next = new CombineSortedLinkedList.LinkedList(4);
        l3.next.next = new CombineSortedLinkedList.LinkedList(5);

        CombineSortedLinkedList.LinkedList l4 = new CombineSortedLinkedList.LinkedList(6);
        l4.next = new CombineSortedLinkedList.LinkedList(6);
        l4.next.next = new CombineSortedLinkedList.LinkedList(7);

        CombineSortedLinkedList.LinkedList l5 = new CombineSortedLinkedList.LinkedList(1);
        l5.next = new CombineSortedLinkedList.LinkedList(4);
        l5.next.next = new CombineSortedLinkedList.LinkedList(5);

        List<CombineSortedLinkedList.LinkedList> list = new ArrayList<>(List.of(l1, l2, l3, l4, l5));

        CombineSortedLinkedList.LinkedList ans = obj.solve(list);
        List<Integer>expectedAns = new ArrayList<>(List.of(1, 1, 2, 2, 2, 2, 3, 4, 4, 5, 5, 5, 6, 6, 7));
        List<Integer> ansA = new ArrayList<>();
        for (CombineSortedLinkedList.LinkedList node = ans; node != null; node = node.next) {
            ansA.add(node.val);
        }
        assertEquals(expectedAns, ansA);
    }
}