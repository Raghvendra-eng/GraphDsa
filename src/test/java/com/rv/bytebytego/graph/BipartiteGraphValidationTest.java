package com.rv.bytebytego.graph;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BipartiteGraphValidationTest {

    BipartiteGraphValidation obj = new BipartiteGraphValidation();

    @Test
    public void solve() {
        assertTrue(obj.solve(new int[][]{{1, 4}, {0, 2}, {1}, {4}, {0, 3}}));

        assertFalse(obj.solve(new int[][]{{1, 4}, {0, 2}, {1, 3}, {2, 4}, {0, 3}}));
    }

}