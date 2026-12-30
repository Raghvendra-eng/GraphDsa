package com.rv.bytebytego.graph;

import java.util.*;
//0: Empty
//1: Uninfected
//2: Infected
public class MatrixInfection {

    public int solve(int[][] mat) {
        int [][]direction = new int[][] {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        Set<List<Integer>> uninfected = new HashSet<>();

        Queue<List<Integer>> infected = new ArrayDeque<>();

        for (int row = 0; row < mat.length; row++) {
            for ( int col = 0; col < mat[0].length; col++) {
                List<Integer> entry = List.of(row, col);
                if (mat[row][col] == 1) {
                    uninfected.add(entry);
                } else if (mat[row][col] == 2) {
                    infected.offer(entry);
                }
            }
        }

        if (uninfected.isEmpty()) return 0;

        int count = infected.size();
        int ans = 0;

        while (!infected.isEmpty()) {
            List<Integer> entry = infected.poll();
            count--;

            for ( int i = 0; i < direction.length; i++) {
                if (isValid(entry.get(0)+direction[i][0], entry.get(1)+ direction[i][1], mat, uninfected)) {
                    uninfected.remove(List.of(entry.get(0)+direction[i][0], entry.get(1)+ direction[i][1]));
                    infected.add(List.of(entry.get(0)+direction[i][0], entry.get(1)+ direction[i][1]));
                }
            }
            if (count == 0) {
                ans++;
                count = infected.size();
            }
            if (uninfected.isEmpty()) return ans+1;
        }
        if (!uninfected.isEmpty()) return -1;
        return ans;
    }

    private boolean isValid(int x, int y, int[][]mat, Set<List<Integer>> uninfected) {
        return (x >=0 && y >= 0 && x < mat.length && y < mat[x].length) && (mat[x][y] == 1) && uninfected.contains(List.of(x, y));
    }
}
