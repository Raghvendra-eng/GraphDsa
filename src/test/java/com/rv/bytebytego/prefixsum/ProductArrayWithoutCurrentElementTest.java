package com.rv.bytebytego.prefixsum;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ProductArrayWithoutCurrentElementTest {

    ProductArrayWithoutCurrentElement obj = new ProductArrayWithoutCurrentElement();

    @Test
    public void test() {
        assertTrue(Arrays.equals(new int[]{60, 40, 120, 30, 24}, obj.solve(new int[]{2, 3, 1, 4, 5})));


        assertTrue(Arrays.equals(new int[]{0, 0, 9, 0, 0}, obj.solve(new int[]{-1, 1, 0, -3, 3})));


        assertTrue(Arrays.equals(new int[]{0, 0, 0, 0}, obj.solve(new int[]{0, 4, 0, 2})));
    }

}