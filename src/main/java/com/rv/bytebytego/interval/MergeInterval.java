package com.rv.bytebytego.interval;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeInterval {

    public int[][] solve(int [][]intervals) {
        Arrays.sort(intervals, (a, b) -> a[0]-b[0]);

        List<List<Integer>> ans = new ArrayList<>();

        for (int[] interval: intervals) {
            if (ans.size() == 0) {
                ans.add(new ArrayList<>(List.of(interval[0], interval[1])));
            } else if (ans.get(ans.size()-1).get(1) < interval[0]) {
                ans.add(new ArrayList<>(List.of(interval[0], interval[1])));
            } else {
                List<Integer> topList = ans.get(ans.size()-1);
                topList.set(1, Math.max(topList.get(1), interval[1]));
            }
        }
        int [][]solution = ans.stream().map(innerList -> innerList.stream().mapToInt(Integer::intValue).toArray()).toArray(int[][]::new);
        return solution;
    }
}
