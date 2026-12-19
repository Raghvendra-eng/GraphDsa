package com.rv.bytebytego.interval;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IdentifyIntervalOverlap {

    public int[][] solve(int[][] a, int [][] b) {
        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(a, (x, y) -> x[0] - y [0]);
        Arrays.sort(b, (x, y) -> x[0] - y [0]);
        int i = 0, j = 0;
        while (i < a.length && j < b.length) {
            if (a[i][0] <= b[j][0] && a[i][1] >= b[j][0]) {
                ans.add(List.of(b[j][0], Math.min(a[i][1], b[j][1])));
                if (a[i][1] < b[j][1]) i++;
                else if (a[i][1] == b[j][1]) {
                    i++;
                    j++;
                } else j++;
            } else if (a[i][0] > b[j][0] && b[j][1] >= a[i][0]) {
                ans.add(List.of(a[i][0], Math.min(a[i][1], b[j][1])));
                if (a[i][1] < b[j][1]) i++;
                else if (a[i][1] == b[j][1]) {
                    i++;
                    j++;
                } else j++;
            } else {
                if (a[i][0] < b[j][0])
                    i++;
                else
                    j++;
            }

        }
        return ans.stream().map(internalArray -> internalArray.stream().mapToInt(Integer::intValue).toArray()).toArray(int[][]::new);
    }
}
