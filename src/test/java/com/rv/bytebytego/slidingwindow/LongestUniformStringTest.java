package com.rv.bytebytego.slidingwindow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class LongestUniformStringTest {
    LongestUniformString obj = new LongestUniformString();
    @Test
    void solve() {
        assertEquals(5, obj.solve("aabcdcca", 2));
        assertEquals(8, obj.solve("aabcbcca", 2));
    }
}