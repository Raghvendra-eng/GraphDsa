package com.rv.bytebytego.priorityqueue;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class SortKSortedArrayTest {

    SortKSortedArray obj = new SortKSortedArray();

    @Test
    public void test() {
        int []ans = new int[]{1, 2, -1, 1, 2};
        obj.solve(ans, 3);
        int []expectedAns = new int[] {-1, 1, 1, 2, 2};
        assertTrue(Arrays.equals(expectedAns, ans));
    }

}