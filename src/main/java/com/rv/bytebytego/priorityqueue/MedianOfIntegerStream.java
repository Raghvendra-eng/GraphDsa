package com.rv.bytebytego.priorityqueue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class MedianOfIntegerStream {

    private PriorityQueue<Integer> leftHalf;
    private PriorityQueue<Integer> rightHalf;

    public MedianOfIntegerStream() {
        leftHalf = new PriorityQueue<>(Collections.reverseOrder());
        rightHalf = new PriorityQueue<>();
    }

    public void add(int val) {
        if (leftHalf.isEmpty() || leftHalf.peek() >= val) {
            leftHalf.add(val);
        } else {
            rightHalf.add(val);
        }

        if ((leftHalf.size() + rightHalf.size())%2 == 0) {
            while (leftHalf.size() > rightHalf.size()) {
                rightHalf.add(leftHalf.poll());
            }
            while (rightHalf.size() > leftHalf.size()) {
                leftHalf.add(rightHalf.poll());
            }
        } else {
            while (leftHalf.size() < (leftHalf.size()+rightHalf.size()+1)/2) {
                leftHalf.add(rightHalf.poll());
            }
            while (leftHalf.size() > (leftHalf.size()+rightHalf.size()+1)/2) {
                rightHalf.add(leftHalf.poll());
            }
        }
    }

    public double getMedian() {
        if (leftHalf.size() == rightHalf.size()) {
            return 1.0*(leftHalf.peek()+rightHalf.peek())/2;
        }
        return leftHalf.peek();
    }
}
