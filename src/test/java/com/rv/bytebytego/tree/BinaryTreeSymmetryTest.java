package com.rv.bytebytego.tree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeSymmetryTest {

    BinaryTreeSymmetry obj = new BinaryTreeSymmetry();

    @Test
    public void test() {
        Node head = new Node(5);
        assertTrue(obj.solve(head));
        head.left = new Node(2);
        assertFalse(obj.solve(head));
        head.right = new Node(2);
        assertTrue(obj.solve(head));
        head.left.left = new Node(1);
        head.left.right = new Node(4);
        head.right.left = new Node(4);
        head.right.right = new Node(1);
        head.left.right.left = new Node(3);
        head.right.left.right = new Node(3);

        assertTrue(obj.solve(head));
    }

}