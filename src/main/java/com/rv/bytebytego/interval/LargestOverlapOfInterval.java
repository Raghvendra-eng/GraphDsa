package com.rv.bytebytego.interval;

public class LargestOverlapOfInterval {

    public int solve(int[][]intervals) {
        int maxi = Integer.MIN_VALUE;
        for (int i = 0; i < intervals.length; i++) {
            maxi = Math.max(maxi, intervals[i][1]);
        }

        int arr[] = new int[maxi+2];

        for (int i = 0; i < intervals.length; i++) {
            arr[intervals[i][0]] += 1;
            arr[intervals[i][1]+1] -= 1;
        }

        int ans = arr[0];
        for (int i = 1; i <= maxi; i++) {
            arr[i] += arr[i-1];
            ans = Math.max(ans, arr[i]);
        }
        return ans;
    }
}
