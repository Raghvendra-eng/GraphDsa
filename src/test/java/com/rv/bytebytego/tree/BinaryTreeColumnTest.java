package com.rv.bytebytego.tree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeColumnTest {

    BinaryTreeColumn obj = new BinaryTreeColumn();

    @Test
    public void test() {
        int [][]expectedAns = new int[][]{
                {2},
                {9},
                {5, 1, 4},
                {3},
                {7},
        };
        Node head = new Node(5);
        head.left = new Node(9);
        head.right = new Node(3);
        head.left.left = new Node(2);
        head.left.right = new Node(1);
        head.right.left = new Node(4);
        head.right.right = new Node(7);
        int [][]ans = obj.solve(head);
        assertEquals(expectedAns.length, ans.length);

        for (int i = 0; i < expectedAns.length; i++) {
            assertArrayEquals(expectedAns[i], ans[i]);
        }
    }

}