package com.rv.bytebytego.linklist;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache {
    private final int capacity;

    private final Map<Integer, Integer> map;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new LinkedHashMap<>();
    }

    public Integer get(int key) {
        if (!map.containsKey(key))
            return null;
        int ans = map.get(key);
        map.remove(key);
        map.put(key, ans);
        return ans;
    }

    public void put(int key, int value) {
        if (map.containsKey(key))
            map.remove(key);
        map.put(key, value);
        if (map.size() > this.capacity) {
            Iterator<Integer> itr = map.keySet().iterator();
            int firstKey = itr.next();
            map.remove(firstKey);
        }
    }
}
