package com.rv.bytebytego.stacks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RepeatedRemovalOfAdjacentDuplicatesTest {
    RepeatedRemovalOfAdjacentDuplicates obj = new RepeatedRemovalOfAdjacentDuplicates();
    @Test
    void solve() {
        assertEquals("c", obj.solve("aacabba"));
        assertEquals("a", obj.solve("aaa"));
    }
}