package com.rv.bytebytego.tree;

public class HeightBalanceTree {

    public boolean solve(Node head) {
        return heightBalanced(head) != -1;
    }

    private int heightBalanced(Node head) {
        if (head == null)
            return 0;
        int lHeight = heightBalanced(head.left);
        if (lHeight == -1) return -1;
        int rHeight = heightBalanced(head.right);
        if (rHeight == -1 || Math.abs(lHeight-rHeight) > 1) {
            return -1;
        }
        return 1+ Math.max(lHeight, rHeight);
    }
}
