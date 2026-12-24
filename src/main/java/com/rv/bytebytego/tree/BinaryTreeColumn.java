package com.rv.bytebytego.tree;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BinaryTreeColumn {
    private Map<Integer, List<Integer>> map;
    private int minValue, maxValue;
    public BinaryTreeColumn() {
        this.map = new HashMap<>();
    }

    public int[][] solve(Node head) {
        if (head == null) return null;
        this.map = new HashMap<>();
        minValue = 0;
        maxValue = 0;
        binaryTreeColumnHelper(head, 0);
        int [][]ans = new int[maxValue - minValue + 1][];
        for (int i = minValue; i <= maxValue; i++) {
            List<Integer> value = map.get(i);
            ans[i-minValue] = value.stream().mapToInt(Integer::intValue).toArray();
        }
        return ans;
    }

    private void binaryTreeColumnHelper(Node head, int key) {
        if (head == null) return;
        minValue = Math.min(minValue, key);
        maxValue = Math.max(maxValue, key);
        List <Integer> value = map.getOrDefault(key, new ArrayList<>());
        value.add(head.value);
        map.put(key, value);
        binaryTreeColumnHelper(head.left, key-1);
        binaryTreeColumnHelper(head.right, key+1);
    }
}
