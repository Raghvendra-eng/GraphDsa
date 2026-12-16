package com.rv.bytebytego.stacks;

import java.util.ArrayDeque;
import java.util.Deque;

public class MaximumOfSlidingWindow {

    public int[] solve(int []nums, int windowSize) {
        int []ans = new int[nums.length - windowSize + 1];
        int ansIndex = 0;
        Deque<Integer> dq = new ArrayDeque<>();
        for ( int start = 0, end = 0; end < nums.length; ) {
            if ((end - start + 1) <= windowSize) {
                if (dq.isEmpty() || nums[end] <= dq.peekLast()) {
                    dq.offerLast(nums[end]);
                }
                else {
                    while(!dq.isEmpty() && nums[end] > dq.peekLast())
                        dq.pollLast();
                    dq.offerLast(nums[end]);
                }
                if ((end - start + 1) == windowSize) {
                    ans[ansIndex++] = dq.peekFirst();
                }
                end++;
            } else {
                if (dq.peekFirst() == nums[start]) {
                    dq.pollFirst();
                }
                start++;
            }
        }
        return ans;
    }
}
