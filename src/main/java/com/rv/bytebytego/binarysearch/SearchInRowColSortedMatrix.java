package com.rv.bytebytego.binarysearch;

public class SearchInRowColSortedMatrix {

    public boolean solve(int[][] mat, int target) {
        int n = mat.length;
        if (n == 0)
            return false;
        int m = mat[0].length;
        if (mat[0][0] > target || mat[n-1][m-1] < target) {
            return false;
        }
        int start = 0, end = n*m - 1, mid;
        while (start <= end) {
            mid = start + (end - start)/2;
            int row = (mid)/m;
            int col = mid%m;
            if (mat[row][col] == target) return true;
            if (mat[row][col] > target) end = mid - 1;
            else start = mid + 1;
        }
        return false;
    }
}
