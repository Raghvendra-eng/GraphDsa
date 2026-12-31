package com.rv.bytebytego.graph;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestIncreasingPathTest {
    LongestIncreasingPath obj = new LongestIncreasingPath();
    @Test
    public void test() {
        assertEquals(5, obj.solve(new int[][]{{1, 5, 8}, {3, 4, 4}, {7, 9, 2}}));
    }

}