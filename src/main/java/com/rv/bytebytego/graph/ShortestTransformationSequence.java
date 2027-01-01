package com.rv.bytebytego.graph;

import java.util.*;

public class ShortestTransformationSequence {

    public int solve(String start, String end, String[] dictionary) {
        Map<String, List<String>> graph = createGraph(dictionary);
        if (!graph.containsKey(end))
            return 0;
        if (!graph.containsKey(start)) {
            for (int i = 0; i < dictionary.length; i++) {
                if (isRelated(start, dictionary[i])) {
                    List<String> entry = graph.getOrDefault(start, new ArrayList<>());
                    entry.add(dictionary[i]);
                    graph.put(start, entry);
                }
            }
        }
        return bfs(graph, start, end);
    }

    private int bfs(Map<String, List<String>> graph, String start, String end) {

        Queue<String> q = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        q.add(start);
        visited.add(start);
        int count = 1, ans = 0;
        while (!q.isEmpty()) {
            String str = q.poll();
            count--;
            if (str.equals(end)) return ans+1;
            for (String neighbour : graph.getOrDefault(str, new ArrayList<>())) {
                if (!visited.contains(neighbour)) {
                    q.add(neighbour);
                    visited.add(neighbour);
                }
            }
            if (count  == 0) {
                ans++;
                count = q.size();
            }
        }

        return 0;
    }

    private Map<String, List<String>> createGraph(String[] dictionary) {
        Map<String, List<String>> graph = new HashMap<>();

        for (int i = 0; i < dictionary.length; i++) {
            for (int j = i+1; j < dictionary.length; j++) {
                if (isRelated(dictionary[i], dictionary[j])) {
                    List<String> entry = graph.getOrDefault(dictionary[i], new ArrayList<>());
                    entry.add(dictionary[j]);
                    graph.put(dictionary[i], entry);
                    entry = graph.getOrDefault(dictionary[j], new ArrayList<>());
                    entry.add(dictionary[i]);
                    graph.put(dictionary[j], entry);
                }
            }
        }
        return graph;
    }

    private boolean isRelated(String s, String s1) {
        if (s.length() != s1.length()) return false;
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
        }
        int count = 0;
        for (int i = 0; i < s1.length(); i++) {
            if(!map.containsKey(s1.charAt(i)))
                count++;
            else {
                map.put(s1.charAt(i), map.get(s1.charAt(i))-1);
                if (map.get(s1.charAt(i)) == 0) {
                    map.remove(s1.charAt(i));
                }
            }
        }
        return (count == 1);
    }
}
