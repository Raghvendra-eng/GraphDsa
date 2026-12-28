package com.rv.bytebytego.greedy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GasStationTest {

    GasStation obj = new GasStation();

    @Test
    public void test() {
        assertEquals(1, obj.solve(new int[]{2, 5, 1, 3}, new int[]{3, 2, 1, 4}));
        assertEquals(-1, obj.solve(new int[]{2, 5, 1, 3}, new int[]{3, 2, 1, 9}));
    }

}