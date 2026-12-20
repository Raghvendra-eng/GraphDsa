package com.rv.bytebytego.prefixsum;

import java.util.HashMap;
import java.util.Map;

public class KsumSubArray {

    public int solve(int []nums, int k) {
        int sum = 0, ans = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        for (int no : nums) {
            sum+=no;
            if (map.containsKey(sum - k)) {
                ans += map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0)+1);
        }

        return ans;
    }
}
