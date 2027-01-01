package com.rv.bytebytego.graph;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MergingCommunitiesTest {

    MergingCommunities obj = new MergingCommunities();

    @Test
    public void test() {
        obj.connect(0, 1);
        obj.connect(1, 2);
        assertEquals(1, obj.getCommunitySize(3));
        assertEquals(3, obj.getCommunitySize(0));
        obj.connect(3, 4);
        assertEquals(2, obj.getCommunitySize(4));
    }

}