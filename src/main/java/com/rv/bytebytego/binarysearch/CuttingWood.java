package com.rv.bytebytego.binarysearch;

public class CuttingWood {

    public int solve(int[] heights, int k) {
        int least = 0, highest = 0, middle, ans, sum = 0;

        for(int height: heights) {
            highest = Math.max(highest, height);
            sum += height;
        }

        if (sum < k) return - 1;

        ans = 0;
        while (least <= highest) {
            middle = least + (highest - least)/2;

            if (countHeight(heights, middle) >= k) {
                ans = Math.max(ans, middle);
                least = middle + 1;
            } else {
                highest = middle - 1;
            }
        }
        return ans;
    }

    private int countHeight(int[] heights, int middle) {
        int count = 0;

        for (int height: heights) {
            count = count + ((height - middle) >= 0 ? (height - middle) : 0);
        }
        return count;
    }
}
