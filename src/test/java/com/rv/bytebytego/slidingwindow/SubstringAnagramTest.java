package com.rv.bytebytego.slidingwindow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SubstringAnagramTest {

    SubstringAnagram obj = new SubstringAnagram();

    @Test
    void solve() {
        assertEquals(2, obj.solve("caabab", "aba"));
    }

    @Test
    void solve1() {
        assertEquals(2, obj.solve1("caabab", "aba"));
    }
}