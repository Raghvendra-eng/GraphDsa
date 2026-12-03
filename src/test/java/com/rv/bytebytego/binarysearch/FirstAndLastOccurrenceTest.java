package com.rv.bytebytego.binarysearch;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FirstAndLastOccurrenceTest {
    FirstAndLastOccurrence obj = new FirstAndLastOccurrence();
    @Test
    void solve() {
        int []ans = obj.solve(new int[]{1, 2, 3, 4, 4, 4, 5, 6, 7, 8, 9, 10, 11}, 4);
        int []expectedAns = new int[]{3, 5};
        assertEquals(expectedAns.length, ans.length);
        assertEquals(expectedAns[0], ans[0]);
        assertEquals(expectedAns[1], ans[1]);
    }
}