package com.rv.bytebytego.prefixsum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KsumSubArrayTest {

    KsumSubArray obj = new KsumSubArray();

    @Test
    public void test() {
        assertEquals(3, obj.solve(new int[]{1, 2, -1, 1, 2}, 3));
    }

}