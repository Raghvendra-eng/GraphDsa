package com.rv.bytebytego.graph;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatrixInfectionTest {

    MatrixInfection obj = new MatrixInfection();

    @Test
    public void test() {
        assertEquals(3, obj.solve(new int[][]{{1, 1, 1, 0}, {0, 0, 2, 1}, {0, 1, 1, 0}}));
    }

}