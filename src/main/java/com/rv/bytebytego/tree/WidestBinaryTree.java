package com.rv.bytebytego.tree;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

public class WidestBinaryTree {
    record MinMaxLevel(Node node, int level, int index) {}
    public int solve(Node head) {
        if (head == null) return 0;
        Queue<MinMaxLevel> q = new ArrayDeque<>();
        Map<Integer, Integer> least = new HashMap<>();
        Map<Integer, Integer> most = new HashMap<>();
        q.add(new MinMaxLevel(head, 0, 0));
        while (!q.isEmpty()) {
            MinMaxLevel record = q.poll();
            if (!least.containsKey(record.level()))
            least.put(record.level(), record.index());
            most.put(record.level(), record.index());
            if (record.node().left != null)
                q.offer(new MinMaxLevel(record.node().left, record.level()+1, record.index()*2+1));
            if (record.node().right != null)
                q.offer(new MinMaxLevel(record.node().right, record.level()+1, record.index()*2+2));
        }
        int ans = 0;
        for (Integer level: least.keySet()) {
            ans = Math.max(ans, most.get(level) - least.get(level) + 1);
        }
        return ans;
    }
}
