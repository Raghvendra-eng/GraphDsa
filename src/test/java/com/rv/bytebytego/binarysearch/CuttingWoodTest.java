package com.rv.bytebytego.binarysearch;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CuttingWoodTest {

    CuttingWood obj = new CuttingWood();
    @Test
    void solve() {
        assertEquals(3, obj.solve(new int[]{2, 6, 3, 8}, 7));
    }
}