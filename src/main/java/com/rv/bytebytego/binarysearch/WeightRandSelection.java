package com.rv.bytebytego.binarysearch;

import java.util.Random;

public class WeightRandSelection {
    private int[] weight;

    public WeightRandSelection(int[] weight) {
        this.weight = weight;
    }
    public int getRandom() {
        int []prefixSum = new int[this.weight.length];
        prefixSum[0] = this.weight[0];
        for (int i = 1; i < this.weight.length; i++) {
            prefixSum[i] = this.weight[i] + prefixSum[i-1];
        }
        Random random = new Random();
        int randomInt = random.nextInt(prefixSum[this.weight.length - 1]);
        int index = upperBound(prefixSum, randomInt);
        if (index == -1) return -1;
        return weight[index];
    }

    private int upperBound(int[] nums, int target) {
        int start = 0, end = nums.length - 1, mid;
        while (start < end) {
            mid = start + (end-start)/2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target)
                start = mid + 1;
            else
                end = mid;
        }
        return end;
    }
}
