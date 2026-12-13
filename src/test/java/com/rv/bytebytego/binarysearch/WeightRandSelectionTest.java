package com.rv.bytebytego.binarysearch;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WeightRandSelectionTest {
    WeightRandSelection obj = new WeightRandSelection(new int[]{3, 1, 2, 4});
    @Test
    void getRandom() {
        assertNotNull(obj.getRandom());
    }
}