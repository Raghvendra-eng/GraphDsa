package com.rv.bytebytego.tree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HeightBalanceTreeTest {

    HeightBalanceTree obj = new HeightBalanceTree();

    @Test
    public void solve() {
        Node head = new Node(5);
        // left subtree
        head.left = new Node(2);
        head.left.left = new Node(1);
        head.left.right = new Node(4);
        head.left.right.left = new Node(3);

        // right subtree

        head.right = new Node(7);
        head.right.right = new Node(9);
        head.right.right.left = new Node(6);

        assertFalse(obj.solve(head));

        head.right.left = new Node(1);
        assertTrue(obj.solve(head));
    }

}