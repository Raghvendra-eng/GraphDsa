package com.rv.bytebytego.interval;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LargestOverlapOfIntervalTest {

    LargestOverlapOfInterval obj = new LargestOverlapOfInterval();

    @Test
    public void test(){
        assertEquals(3, obj.solve(new int[][]{{1, 3}, {5, 7}, {2, 6}, {4, 8}}));
    }

}