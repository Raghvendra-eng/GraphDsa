package com.rv.bytebytego.binarysearch;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InsertionIndexTest {
    InsertionIndex obj = new InsertionIndex();
    @Test
    void solve() {
        assertEquals(2, obj.solve(new int[]{1, 2, 4, 5, 7, 8, 9}, 4));
        assertEquals(4, obj.solve(new int[]{1, 2, 4, 5, 7, 8, 9}, 6));
    }
}