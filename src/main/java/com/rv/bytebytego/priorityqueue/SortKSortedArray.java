package com.rv.bytebytego.priorityqueue;

import java.util.PriorityQueue;

public class SortKSortedArray {

    public void solve(int []nums, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int indexToAdd = 0;
        for (int index = 0; index < nums.length; index++) {
            pq.add(nums[index]);
            if (pq.size() == (k+1)) {
                nums[indexToAdd++] = pq.poll();
            }
        }

        while (!pq.isEmpty()) {
            nums[indexToAdd++] = pq.poll();
        }
    }
}
