package com.rv.bytebytego.greedy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CandiesTest {

    Candies obj = new Candies();

    @Test
    public void test() {
        assertEquals(12, obj.solve(new int[]{4, 3, 2, 4, 5, 1}));

        assertEquals(4, obj.solve(new int[]{1, 3, 3}));
    }

}