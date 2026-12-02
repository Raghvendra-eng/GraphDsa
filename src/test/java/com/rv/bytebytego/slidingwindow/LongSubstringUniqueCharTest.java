package com.rv.bytebytego.slidingwindow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongSubstringUniqueCharTest {
    LongSubstringUniqueChar obj = new LongSubstringUniqueChar();
    @Test
    void solve() {
//        assertEquals(3, obj.solve("abcba"));
        assertEquals(3, obj.solve("abcabcbb"));
//        assertEquals(1, obj.solve("aaaaa"));
    }
}