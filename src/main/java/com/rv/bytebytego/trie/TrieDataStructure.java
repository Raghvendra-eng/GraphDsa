package com.rv.bytebytego.trie;

import java.util.Set;

public class TrieDataStructure {
    private Trie head;

    public TrieDataStructure() {
        head = new Trie();
    }

    public void insert(String word) {
        if (word.isEmpty()) return;
        Trie ptr = head, prev = null;
        for (Character c : word.toCharArray()) {
            if (!ptr.child.containsKey(c)){
                ptr.child.put(c, new Trie());
            }
            prev = ptr;
            ptr = ptr.child.get(c);
        }
        prev.isEnd = true;
    }

    public boolean search(String word) {
        if (word.isEmpty()) return false;
        Trie ptr = head;
        for (int  i = 0;  i < word.length(); i++) {
            if (!ptr.child.containsKey(word.charAt(i))) return false;
            if ((i+1) == word.length()) return ptr.isEnd;
            ptr = ptr.child.get(word.charAt(i));
        }
        return false;
    }

    public boolean hasPrefix(String word) {
        if (word.isEmpty()) return false;
        Trie ptr = head;
        for (int  i = 0;  i < word.length(); i++) {
            if (!ptr.child.containsKey(word.charAt(i))) return false;
            ptr = ptr.child.get(word.charAt(i));
        }
        return true;
    }
}
