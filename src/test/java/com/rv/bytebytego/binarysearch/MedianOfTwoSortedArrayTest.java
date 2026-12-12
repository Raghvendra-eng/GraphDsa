package com.rv.bytebytego.binarysearch;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MedianOfTwoSortedArrayTest {
    MedianOfTwoSortedArray obj = new MedianOfTwoSortedArray();
    @Test
    void solve() {
        assertEquals(4.0, obj.solve(new int[]{0, 2, 5, 6, 8}, new int[]{1, 3, 7}));
        assertEquals(4.0, obj.solve(new int[]{1, 3, 7}, new int[]{0, 2, 5, 6, 8}));
        assertEquals(5.0, obj.solve(new int[]{0, 2, 5, 6, 8}, new int[]{1, 3, 7, 9}));
    }
}