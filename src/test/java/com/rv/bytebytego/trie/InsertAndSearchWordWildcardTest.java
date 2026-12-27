package com.rv.bytebytego.trie;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InsertAndSearchWordWildcardTest {

    InsertAndSearchWordWildcard obj = new InsertAndSearchWordWildcard();

    @Test
    public void test() {
        obj.insert("band");
        obj.insert("rat");
        assertTrue(obj.search("ra."));
        obj.insert("ran");
        assertTrue(obj.search(".an"));
        assertFalse(obj.search(".a"));
    }
}