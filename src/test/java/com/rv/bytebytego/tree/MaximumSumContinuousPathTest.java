package com.rv.bytebytego.tree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaximumSumContinuousPathTest {

    MaximumSumContinuousPath obj = new MaximumSumContinuousPath();

    @Test
    public void test() {
        Node head = new Node(5);
        head.left = new Node(-10);
        head.right = new Node(8);
        head.left.left = new Node(1);
        head.left.right = new Node(-7);
        head.right.left = new Node(9);
        head.right.right = new Node(7);
        head.left.left.left = new Node(11);
        head.left.right.left = new Node(-1);
        head.right.right.left = new Node(6);
        head.right.right.right = new Node(-3);
        assertEquals(30, obj.solve(head));
    }

}