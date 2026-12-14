package com.rv.bytebytego.stacks;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class NextLarggerNumberToRightTest {

    NextLarggerNumberToRight obj = new NextLarggerNumberToRight();
    @Test
    void solve() {
        int []expectedAns = new int[]{6, 4, 6, -1, -1};
        int []ans = obj.solve(new int[]{5, 2, 4, 6, 1});
        assertTrue(Arrays.equals(expectedAns, ans));
    }

    @Test
    void solve1() {
        int []expectedAns = new int[]{6, 6, -1, 3, 3, -1};
        int []ans = obj.solve(new int[]{5, 1, 6, 2, 2, 3});
        assertTrue(Arrays.equals(expectedAns, ans));
    }
}