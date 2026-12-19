package com.rv.bytebytego.priorityqueue;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MedianOfIntegerStreamTest {
    MedianOfIntegerStream obj = new MedianOfIntegerStream();
    @Test
    public void test(){
        obj.add(3);
        obj.add(6);
        assertEquals(4.5, obj.getMedian());
        obj.add(1);
        assertEquals(3.0, obj.getMedian());
    }

}