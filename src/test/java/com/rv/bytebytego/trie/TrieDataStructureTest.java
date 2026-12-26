package com.rv.bytebytego.trie;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TrieDataStructureTest {

    @Test
    public void test() {
        TrieDataStructure obj = new TrieDataStructure();
        obj.insert("top");
        obj.insert("bye");
        assertTrue(obj.hasPrefix("to"));
        assertFalse(obj.search("to"));
        obj.insert("to");
        assertTrue(obj.search("to"));
    }

}