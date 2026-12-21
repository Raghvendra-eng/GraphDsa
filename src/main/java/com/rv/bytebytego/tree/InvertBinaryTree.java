package com.rv.bytebytego.tree;

public class InvertBinaryTree {

    public void solve(Node head) {
        if(head == null) return;

        Node temp = head.left;
        head.left = head.right;
        head.right = temp;

        solve(head.left);
        solve(head.right);
    }
}
