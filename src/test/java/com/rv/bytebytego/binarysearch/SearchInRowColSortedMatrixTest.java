package com.rv.bytebytego.binarysearch;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SearchInRowColSortedMatrixTest {

    SearchInRowColSortedMatrix obj = new SearchInRowColSortedMatrix();
    @Test
    void solve() {
        assertTrue(obj.solve(new int[][]{
                {2, 3, 4, 6},
                {7, 10, 11, 17},
                {20, 21, 24, 37}
        }, 21));

        assertTrue(obj.solve(new int[][]{
                {2, 3, 4, 6},
                {7, 10, 11, 17},
                {20, 21, 24, 37}
        }, 2));

        assertTrue(obj.solve(new int[][]{
                {2, 3, 4, 6},
                {7, 10, 11, 17},
                {20, 21, 24, 37}
        }, 11));

        assertFalse(obj.solve(new int[][]{
                {2, 3, 4, 6},
                {7, 10, 11, 17},
                {20, 21, 24, 37}
        }, 12));
    }
}