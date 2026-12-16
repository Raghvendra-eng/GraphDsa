package com.rv.bytebytego.stacks;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MaximumOfSlidingWindowTest {
    MaximumOfSlidingWindow obj = new MaximumOfSlidingWindow();
    @Test
    void solve() {
        assertTrue(Arrays.equals(new int[]{4, 4, 4, 2}, obj.solve(new int[]{3, 2, 4, 1, 2, 1, 1}, 4)));
        assertTrue(Arrays.equals(new int[]{3, 3, 5, 5, 6, 7}, obj.solve(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3)));
        assertTrue(Arrays.equals(new int[]{3, 3, 4, 5, 5, 5, 6}, obj.solve(new int[]{1, 2, 3, 1, 4, 5, 2, 3, 6}, 3)));
    }
}