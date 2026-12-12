package com.rv.bytebytego.binarysearch;

public class MedianOfTwoSortedArray {

    public double solve(int[] a, int[] b) {

        if (a.length == 0 && b.length == 0) {
            return 0;
        }

        if (a.length == 0) {
            return median(b);
        }

        if (b.length == 0) {
            return median(a);
        }

        if (a.length > b.length)
            return solve(b, a);

        int req = (a.length + b.length+1)/2;
        int start = 0, end = Math.min(a.length - 1, req-1), mid;

        while(start <= end) {
            mid = start + (end - start)/2;
            int indexB = req - (mid + 1) - 1;
            if (Math.max(a[mid], b[indexB]) < Math.min(getValue(a, mid+1), getValue(b, indexB+1))) {
                if ((a.length + b.length)%2 == 0) {
                    return (Math.max(a[mid], b[indexB]) + Math.min(getValue(a, mid+1), getValue(b, indexB+1)))/2;
                }
                return Math.max(a[mid], b[indexB]);
            }

            if (a[mid] > getValue(b, indexB+1)) end = mid -1;
            else start= mid + 1;
        }
        return -1;
    }

    private double getValue(int[] a, int i) {
        if (a.length > i) return a[i];
        return Integer.MAX_VALUE;
    }

    private double median(int[] b) {
        if ((b.length & 1) == 1) {
            return b[b.length/2];
        }
        int mid = b.length/2;
        return 1.0*(b[mid] + b[mid-1])/2.0;
    }
}
