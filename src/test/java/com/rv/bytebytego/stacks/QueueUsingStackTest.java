package com.rv.bytebytego.stacks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueueUsingStackTest {

    QueueUsingStack q= new QueueUsingStack();

    @Test
    public void test() {
        q.enqueue(1);
        q.enqueue(2);
        assertEquals(1, q.dequeue());
        q.enqueue(3);
        assertEquals(2, q.peek());
    }

}