package com.rv.bytebytego.tree;

import java.util.ArrayList;
import java.util.List;

public class KthSmallestNumberBST {

    public int solve(Node head, int k) {
        List<Integer> inorderTraversal = new ArrayList<>();

        inorder(head, inorderTraversal);

        return inorderTraversal.size() >= k ? inorderTraversal.get(k-1) : 1;
    }

    private void inorder(Node head, List<Integer> inorderTraversal) {
        if (head == null)
            return;

        inorder(head.left, inorderTraversal);
        inorderTraversal.add(head.value);
        inorder(head.right, inorderTraversal);
    }
}
