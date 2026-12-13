package com.rv.bytebytego.binarysearch;

public class LocalMaxima {

    public int solve(int []nums) {
        int start = 0 , end = nums.length - 1, mid;

        while (start <= end) {
            mid = end - (end - start)/2;
            if (isLocalMaxima(start, nums)) return start;
            if (isLocalMaxima(end, nums)) return end;
            if (isLocalMaxima(mid, nums)) return mid;

            if (mid + 1 < nums.length && nums[mid] < nums[mid + 1])
                start = mid + 1;
            else
                end = mid - 1;
        }
        return -1;
    }

    public boolean isLocalMaxima(int index, int[] nums) {
        int prev = index - 1, next = index + 1;
        if (prev < 0 && next >= nums.length) {
            return true;
        }

        if (prev < 0) {
            return nums[index] > nums[next];
        }

        if (next >= nums.length) {
            return nums[index] > nums[prev];
        }

        return nums[index] > nums[prev] && nums[index] > nums[next];
    }
}
