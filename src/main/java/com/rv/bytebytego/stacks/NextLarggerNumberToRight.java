package com.rv.bytebytego.stacks;

import java.util.Stack;

public class NextLarggerNumberToRight {

    public int[] solve(int[] nums) {
        int[] ans = new int[nums.length];
        if (nums.length == 0) {
            return ans;
        }

        Stack<Integer> stack = new Stack<>();

        for ( int index = nums.length - 1; index >=0; index--) {
            while(!stack.isEmpty() && stack.peek() <= nums[index]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                ans[index] = -1;
            } else {
                ans[index] = stack.peek();
            }
            stack.push(nums[index]);
        }
        return ans;
    }
}
