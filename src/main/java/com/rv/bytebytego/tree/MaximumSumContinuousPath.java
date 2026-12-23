package com.rv.bytebytego.tree;

public class MaximumSumContinuousPath {
    private int ans;
    public int solve(Node head) {
        if (head == null) return 0;
        ans = Integer.MIN_VALUE;
        maximumSum(head);
        return ans;
    }

    private int maximumSum(Node head) {
        if (head == null) return 0;

        int lsum = maximumSum(head.left);
        int rsum = maximumSum(head.right);
        int maxi = Math.max(head.value, Math.max(lsum, rsum) + head.value);
        ans = Math.max(ans, Math.max(maxi, lsum+ rsum + head.value));
        return maxi;
    }
}
