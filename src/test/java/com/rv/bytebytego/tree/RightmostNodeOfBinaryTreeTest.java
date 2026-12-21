package com.rv.bytebytego.tree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RightmostNodeOfBinaryTreeTest {

    RightmostNodeOfBinaryTree obj = new RightmostNodeOfBinaryTree();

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

        assertArrayEquals(new int[]{5, 7, 9, 6}, obj.solve(head));
    }

    @Test
    public void solve1() {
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
        head.right.left = new Node(6);

        assertArrayEquals(new int[]{1, 3, 6, 11}, obj.solve(head));
    }

}