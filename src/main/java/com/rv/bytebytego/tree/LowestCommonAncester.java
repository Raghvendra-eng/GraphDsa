package com.rv.bytebytego.tree;

import java.util.HashMap;
import java.util.Map;

public class LowestCommonAncester {

    public int solve(Node head, int p, int q) {
        Map<Integer, Integer> indexMap = new HashMap<>();
        int []indexes = new int[]{-1, -1};
        inorder(head, indexMap, p, q, indexes, 0);
        int indexP = indexes[0], indexQ = indexes[1];
        while(indexP != indexQ) {
            if (indexP > indexQ) indexP = (indexP -1)/2;
            else indexQ = (indexQ-1)/2;
        }
        return indexMap.get(indexP);
    }

    private void inorder(Node head, Map<Integer, Integer> map, int p, int q, int []indexes, int index) {
        if (head == null) return;
        if (head.value == p)
            indexes[0] = index;
        else if (head.value == q)
            indexes[1] = index;
        map.put(index, head.value);
        if (indexes[0] != -1 && indexes[1] != -1)
            return;
        inorder(head.left, map, p, q, indexes,2*index + 1);
        inorder(head.right, map, p, q, indexes,2*index + 2);
    }

}
