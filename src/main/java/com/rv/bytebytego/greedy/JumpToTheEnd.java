package com.rv.bytebytego.greedy;

public class JumpToTheEnd {

    public boolean solve(int []nums) {
        if(nums.length == 0)
            return true;
        int maxReachableIndex = 0;

        for (int i = 0; i <= maxReachableIndex; i++) {
            maxReachableIndex = Math.max(maxReachableIndex, i+nums[i]);
            if (maxReachableIndex >= (nums.length-1)) {
                return true;
            }
        }
        return false;
    }
}
