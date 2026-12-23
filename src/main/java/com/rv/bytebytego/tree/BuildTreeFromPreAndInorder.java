package com.rv.bytebytego.tree;

import java.util.HashMap;
import java.util.Map;

public class BuildTreeFromPreAndInorder {

    public Node solve(int []preorder, int[] inorder) {
        if (preorder.length == 0) return null;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        return buildTree(preorder, inorder, 0, 0, inorder.length-1, map);
    }

    private Node buildTree(int[] preorder, int[] inorder, int preorderIndex, int iStart, int iEnd, Map<Integer, Integer> map) {
        if (preorderIndex >= preorder.length) return null;

        if (iStart > iEnd) return null;

        Node head = new Node(preorder[preorderIndex]);
        int pivot = map.get(preorder[preorderIndex]);
        head.left = buildTree(preorder, inorder, preorderIndex+1, iStart, pivot-1, map);
        head.right = buildTree(preorder, inorder, preorderIndex + (pivot-iStart+1), pivot+1, iEnd, map);
        return head;
    }
}
