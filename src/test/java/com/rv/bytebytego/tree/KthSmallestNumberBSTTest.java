package com.rv.bytebytego.tree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KthSmallestNumberBSTTest {

    KthSmallestNumberBST obj = new KthSmallestNumberBST();

    @Test
    public void test(){
        Node head = new Node(5);
        head.left = new Node(2);
        head.right = new Node(7);
        head.left.left = new Node(1);
        head.left.right = new Node(4);
        head.right.left = new Node(6);
        head.right.right = new Node(9);
        assertEquals(6, obj.solve(head, 5));
    }

}