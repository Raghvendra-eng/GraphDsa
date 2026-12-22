package com.rv.bytebytego.tree;

public class ValidateBinarySearchTree {

    public boolean solve(Node head) {
        if (head == null) return true;

        return isBST(head, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean isBST(Node head, int minValue, int maxValue) {
        if (head == null) return true;

        if (head.value <= minValue || head.value >= maxValue)
            return false;

        boolean isLeftBst = isBST(head.left, minValue, head.value);
        if (!isLeftBst) return isLeftBst;
        return isBST(head.right, head.value, maxValue);
    }
}
