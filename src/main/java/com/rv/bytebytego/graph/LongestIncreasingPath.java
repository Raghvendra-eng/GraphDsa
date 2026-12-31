package com.rv.bytebytego.graph;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;

public class LongestIncreasingPath {
    private int ans;
    private final int [][]directions = new int[][] {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    public int solve(int [][]mat) {
        ans = 0;
        if (mat.length == 0) return ans;
        Queue<int[]> q = new ArrayDeque<>();
        for (int i = 0; i < mat.length; i++) {
            for ( int j = 0; j < mat[i].length; j++) {
                if (isMinimumAmongstNeighbour(i, j, mat)) {
                    q.add(new int[]{i, j});
                }
            }
        }

        while (!q.isEmpty()) {
            int []coordinates = q.poll();
            dfs(mat, coordinates[0], coordinates[1], new HashSet<int[]>());
        }

        return ans;
    }

    private void dfs(int[][] mat, int x, int y, HashSet<int[]> visited) {
        int []arr = new int[] {x, y};
        if (isValid(x, y, mat, visited)) {
            visited.add(arr);
            ans = Math.max(ans, visited.size());
        } else {
            return;
        }

        for (int i = 0; i < this.directions.length; i++) {
            int updatedX = x + directions[i][0], updatedY = y + directions[i][1];
            if (isValid(updatedX, updatedY, mat, visited) && mat[x][y] < mat[updatedX][updatedY]) {
                dfs(mat, updatedX, updatedY, visited);
            }
        }
        visited.remove(arr);
    }



    private boolean isValid(int x, int y, int[][] mat, HashSet<int[]> visited) {
        if (x < 0 || x >= mat.length || y < 0 || y >= mat[x].length)
            return false;
        if (visited.contains(new int[]{x, y})) return false;
        return true;
    }

    private boolean isMinimumAmongstNeighbour(int x, int y, int[][] mat) {

        for (int i = 0; i < this.directions.length; i++) {
            int updatedX = x + directions[i][0], updatedY = y + directions[i][1];
            if (updatedX < 0 || updatedX >= mat.length || updatedY < 0 || updatedY >= mat[0].length)
                continue;
            if (mat[updatedX][updatedY] < mat[x][y]) return false;
        }
        return true;
    }
}
