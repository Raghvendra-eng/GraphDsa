package com.rv.bytebytego.trie;

import java.util.HashMap;
import java.util.Map;

public class Trie {
    public Map<Character, Trie> child;
    public boolean isEnd;

    public Trie() {
        child = new HashMap<>();
        isEnd = false;
    }
}
