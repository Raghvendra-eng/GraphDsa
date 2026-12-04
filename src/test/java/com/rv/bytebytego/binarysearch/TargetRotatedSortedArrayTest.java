package com.rv.bytebytego.binarysearch;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TargetRotatedSortedArrayTest {
    TargetRotatedSortedArray obj = new TargetRotatedSortedArray();
    @Test
    void solve() {
        assertEquals(2, obj.solve(new int[]{8, 9, 1, 2, 3, 4, 5, 6, 7}, 1));
        assertEquals(4, obj.solve(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));
        assertEquals(1, obj.solve(new int[]{4, 5, 6, 7, 0, 1, 2}, 5));
        assertEquals(-1, obj.solve(new int[]{4, 5, 6, 7, 0, 1, 2}, 3));
    }
}