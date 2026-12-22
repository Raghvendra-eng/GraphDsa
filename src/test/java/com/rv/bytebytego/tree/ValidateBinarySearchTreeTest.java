package com.rv.bytebytego.tree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidateBinarySearchTreeTest {

    ValidateBinarySearchTree obj = new ValidateBinarySearchTree();

    @Test
    public void test() {
        Node head = new Node(5);
        head.left = new Node(2);
        head.left.left = new Node(1);
        head.left.right = new Node(6);

        head.right = new Node(7);
        head.right.left = new Node(7);
        head.right.right = new Node(9);

        assertFalse(obj.solve(head));
    }

    @Test
    public void test1() {
        Node head = new Node(5);
        head.left = new Node(2);
        head.left.left = new Node(1);
        head.left.right = new Node(4);

        head.right = new Node(7);
        head.right.left = new Node(7);
        head.right.right = new Node(9);

        assertFalse(obj.solve(head));
    }

    @Test
    public void test2() {
        Node head = new Node(5);
        head.left = new Node(2);
        head.left.left = new Node(1);
        head.left.right = new Node(4);

        head.right = new Node(7);
        head.right.left = new Node(6);
        head.right.right = new Node(9);

        assertTrue(obj.solve(head));
    }
}