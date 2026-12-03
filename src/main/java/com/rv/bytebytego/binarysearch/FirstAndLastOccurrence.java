package com.rv.bytebytego.binarysearch;

public class FirstAndLastOccurrence {

    public int[] solve(int[] nums, int target) {
        int ans[] = new int[]{-1, -1};
        int left = findLeftIndex(nums, target);
        if (left == -1 || nums[left] != target) return ans;
        int right = findRightIndex(nums, target, left);
        ans[0] = left;
        ans[1] = right;
        return ans;
    }

    private int findRightIndex(int[] nums, int target, int left) {
        int start = left, mid, end = nums.length - 1;
        while (start < end) {
            mid = end - (end - start)/2;
            if (nums[mid] == target ) start = mid;
            else end = mid - 1;
        }
        return start;
    }

    private int findLeftIndex(int[] nums, int target) {
        int start = 0, mid, end = nums.length - 1;
        if (nums.length == 0) return -1;
        while (start  < end) {
            mid = start + (end - start)/2;
            if (nums[mid] >= target) end = mid;
            else start = mid + 1;
        }
        return nums[end] == target ? end : -1;
    }
}
