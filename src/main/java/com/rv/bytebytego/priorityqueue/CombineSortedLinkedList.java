package com.rv.bytebytego.priorityqueue;

import java.util.List;
import java.util.PriorityQueue;

public class CombineSortedLinkedList {
    public static class LinkedList{
        int val;
        public LinkedList next;
        public LinkedList(int val) {
            this.val = val;
            this.next = null;
        }
    }
    public LinkedList solve(List<LinkedList> list) {
        PriorityQueue<LinkedList> pq= new PriorityQueue<>((a, b) -> a.val - b.val);

        for (LinkedList l: list) {
            pq.add(l);
        }
        LinkedList head = null, prev = null;
        while (!pq.isEmpty()) {
            LinkedList top = pq.poll();
            if (head == null) {
                head = top;
            }
            if (prev != null) {
                prev.next = top;
            }
            prev = top;
            if (top.next != null) {
                pq.add(top.next);
            }
        }
        return head;
    }
}
