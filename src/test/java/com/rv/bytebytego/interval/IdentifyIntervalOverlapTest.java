package com.rv.bytebytego.interval;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IdentifyIntervalOverlapTest {

    IdentifyIntervalOverlap obj = new IdentifyIntervalOverlap();
    @Test
    public void test() {
        int [][]expectedAns = new int[][]{{2, 4}, {5, 6}, {9, 9}};

        int [][]ans = obj.solve(new int[][]{{1, 4}, {5, 6}, {9, 10}}, new int[][]{{2, 7}, {8, 9}});

        assertEquals(expectedAns.length, ans.length);
    }

}