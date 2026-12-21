package com.rv.bytebytego.tree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WidestBinaryTreeTest {

    WidestBinaryTree obj = new WidestBinaryTree();

    @Test
    public void test() {
        Node head = new Node(1);
        // left subtree
        head.left = new Node(2);
        head.left.left = new Node(4);
        head.left.right = new Node(5);
        head.left.left.left = new Node(8);
        head.left.left.right = new Node(9);
        head.left.right.right = new Node(11);

        // right subtree

        head.right = new Node(3);
        head.right.right = new Node(7);
        head.right.right.left = new Node(14);

        assertEquals(7, obj.solve(head));
    }

    @Test
    public void test1() {
        Node head = new Node(1);
        // left subtree
        head.left = new Node(2);
        head.left.right = new Node(5);
        head.left.right.right = new Node(11);

        // right subtree

        head.right = new Node(3);
        head.right.right = new Node(7);

        assertEquals(3, obj.solve(head));
    }
}