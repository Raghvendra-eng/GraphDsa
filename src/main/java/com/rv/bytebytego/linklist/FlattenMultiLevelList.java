package com.rv.bytebytego.linklist;

import java.util.ArrayDeque;
import java.util.Queue;

public class FlattenMultiLevelList {

    public static class Node {
        public Integer value;
        public Node child;
        public Node next;

        public Node( int value) {
            this.value = value;
            this.next = null;
            this.child = null;
        }
    }

    public void solve (Node head) {

        Queue<Node> q = new ArrayDeque<>();
        q.offer(head);
        Node prev = null;
        while (!q.isEmpty()) {
            Node ptr = q.poll();
            if (prev != null) {
                prev.next = ptr;
            }
            while (ptr != null) {
                if(ptr.child != null) {
                    q.offer(ptr.child);
                    ptr.child = null;
                }
                prev = ptr;
                ptr = ptr.next;
            }
        }
    }

    public void solve1(Node head) {

        Node front = head, last = head;
        while (last.next != null)
            last = last.next;
        while (front != null) {
            if(front.child != null) {
                last.next = front.child;
                front.child = null;
                while(last.next != null) last = last.next;
            }
            front = front.next;
        }
    }
}
