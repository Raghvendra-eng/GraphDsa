package com.rv.bytebytego.interval;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MergeIntervalTest {

    MergeInterval obj = new MergeInterval();

    @Test
    public void test() {
        int [][]expectedAns = new int[][]{{1, 5}, {6, 8}};
        int [][]ans = obj.solve(new int[][]{{3, 4}, {7, 8}, {2, 5}, {6, 7}, {1, 4}});
        assertEquals(expectedAns.length , ans.length);

        for (int index = 0; index < expectedAns.length; index++) {
            assertTrue(Arrays.equals(expectedAns[index], ans[index]));
        }
    }

}