package com.rv.bytebytego.greedy;

public class GasStation {

    public int solve(int[] gas, int[] cost) {
        int total = 0;

        for ( int i = 0; i < gas.length; i++) {
            total += (gas[i]-cost[i]);
        }
        if (total < 0) return -1;

        int start = 0;
        total = 0;

        for (int i = 0; i < gas.length; i++) {
            total += (gas[i]-cost[i]);
            if (total < 0) {
                start = i + 1;
                total = 0;
            }
        }

        return start;
    }
}
