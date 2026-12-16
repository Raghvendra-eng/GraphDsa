package com.rv.bytebytego.priorityqueue;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class MostFrequentKElement {

    public String[] solve(String []words, int k) {
        String[] ans = new String[k];

        Map<String, Integer> map = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>((a,b) -> {
            if (map.get(a) == map.get(b)) return b.compareTo(a);
            return (map.get(a) - map.get(b));
        });
        for(String str: words) {
            map.put(str, map.getOrDefault(str, 0)+1);
        }

        for (String str: map.keySet()) {
            pq.add(str);
            if (pq.size() > k) {
                pq.remove();
            }
        }
        int index = k-1;
        while (!pq.isEmpty())
            ans[index--] = pq.remove();

        return ans;
    }
}
