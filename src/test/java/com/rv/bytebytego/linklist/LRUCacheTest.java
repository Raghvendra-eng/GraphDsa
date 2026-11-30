package com.rv.bytebytego.linklist;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LRUCacheTest {

//    Input: [
//    put(1, 100),
//    put(2, 250),
//    get(2),
//    put(4, 300),
//    put(3, 200),
//    get(4),
//    get(1),
//],
//    capacity = 3
//    Output: [250, 300, -1]
    @Test
    public void test() {
        LRUCache cache = new LRUCache(3);
        cache.put(1, 100);
        cache.put(2, 250);
        assertEquals(250, cache.get(2));
        cache.put(4, 300);
        cache.put(3, 200);
        assertEquals(300, cache.get(4));
        assertEquals(null, cache.get(1));
    }

}