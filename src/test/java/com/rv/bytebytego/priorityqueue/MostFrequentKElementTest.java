package com.rv.bytebytego.priorityqueue;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MostFrequentKElementTest {
    MostFrequentKElement obj = new MostFrequentKElement();
    @Test
    void solve() {
        String []expectedAns = new String[] {"go", "byte"};

        assertTrue(Arrays.equals(expectedAns, obj.solve(new String[]{"go", "coding", "byte", "byte", "go", "interview", "go"}, 2)));
    }

    @Test
    void solve1() {
        String []expectedAns = new String[] {"go", "byte"};

        assertTrue(Arrays.equals(expectedAns, obj.solve(new String[]{"go", "coding", "byte", "go", "interview", "go"}, 2)));
    }
}