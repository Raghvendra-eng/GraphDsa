package com.rv.bytebytego.binarysearch;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LocalMaximaTest {
    LocalMaxima obj = new LocalMaxima();
    @Test
    void solve() {
        int []nums = new int[]{1, 4, 3, 2, 3};
        int index = obj.solve(nums);
        if (index == -1) {
            assertEquals(0, index);
        }
        assertTrue(obj.isLocalMaxima(index, nums));
    }

    @Test
    void solve1() {
        int []nums = new int[]{1, 4, 3, 2, 1};
        int index = obj.solve(nums);
        if (index == -1) {
            assertEquals(0, index);
        }
        assertTrue(obj.isLocalMaxima(index, nums));
    }
}