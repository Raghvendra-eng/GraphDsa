package com.rv.bytebytego.tree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BuildTreeFromPreAndInorderTest {

    BuildTreeFromPreAndInorder obj = new BuildTreeFromPreAndInorder();

    @Test
    public void test() {
        Node ansHead = obj.solve(new int[]{5, 9, 2, 3, 4, 7}, new int[]{2, 9, 5, 4, 3, 7});
        assertNotNull(ansHead);
    }

}