package com.rv.bytebytego.tree;

public class BinaryTreeSymmetry {

    public boolean solve(Node head) {
        if (head == null)
            return true;

        return isSymmetric(head.left, head.right);
    }

    private boolean isSymmetric(Node left, Node right) {
        if (left == null && right == null) return true;

        if (left == null || right == null) return false;
        boolean areSymmetricTrees = (left.value == right.value);
        areSymmetricTrees = areSymmetricTrees && isSymmetric(left.left, right.right);
        areSymmetricTrees = areSymmetricTrees && isSymmetric(left.right, right.left);
        return areSymmetricTrees;
    }
}
