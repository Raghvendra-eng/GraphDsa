package com.rv.bytebytego.greedy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class JumpToTheEndTest {
    JumpToTheEnd obj = new JumpToTheEnd();

    @Test
    public void test() {
        assertEquals(true, obj.solve(new int[]{3, 2, 0, 2, 5}));
        assertEquals(false, obj.solve(new int[]{2, 1, 0, 3}));
    }

}