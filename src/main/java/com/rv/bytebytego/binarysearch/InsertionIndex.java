package com.rv.bytebytego.binarysearch;

public class InsertionIndex {

    public int solve(int[] nums, int target) {
        if (nums.length == 0) return 0;
        if (nums[0] > target) return 0;
        if (nums[nums.length - 1] < target) return nums.length;
        int start = 0, mid, end = nums.length - 1;
        while (start <= end) {
            mid = start + (end - start)/2;
            if (nums[mid] == target) return mid;
            if (nums[mid] > target) end = mid -1;
            else start = mid + 1;
        }
        return start;
    }
}
