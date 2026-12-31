package com.rv.bytebytego.graph;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

public class BipartiteGraphValidation {

    public boolean solve(int[][] graph) {
        Set<Integer> c1 = new HashSet<>();
        Set<Integer> c2 = new HashSet<>();
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        c1.add(0);
        while (!queue.isEmpty()) {
            int top = queue.poll();
            for ( int i = 0; i < graph[top].length; i++) {
                if (!c1.contains(graph[top][i]) && !c2.contains(graph[top][i]))
                    queue.add(graph[top][i]);
                if(c1.contains(top) && !c1.contains(graph[top][i])) {
                    c2.add(graph[top][i]);
                } else if (c2.contains(top) && !c2.contains(graph[top][i])) {
                    c1.add(graph[top][i]);
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}
