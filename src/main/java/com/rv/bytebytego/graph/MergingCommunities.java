package com.rv.bytebytego.graph;

import java.util.*;

public class MergingCommunities {
    private Map<Integer, List<Integer>> graph;

    public MergingCommunities() {
        this.graph = new HashMap<>();
    }

    public void connect(int a, int b) {
        List<Integer> neighbour = graph.getOrDefault(a, new ArrayList<>());
        neighbour.add(b);
        graph.put(a, neighbour);
        neighbour = graph.getOrDefault(b, new ArrayList<>());
        neighbour.add(a);
        graph.put(b, neighbour);
    }

    public int getCommunitySize(int x) {
        if (!graph.containsKey(x)) return 1;
        Set<Integer> visited = new HashSet<>();
        visited.add(x);
        dfs(x, visited);
        return visited.size();
    }

    private void dfs(int x, Set<Integer> visited) {

        for (int neighbour: graph.getOrDefault(x, new ArrayList<>())) {
            if (!visited.contains(neighbour)) {
                visited.add(neighbour);
                dfs(neighbour, visited);
            }
        }
    }
}
