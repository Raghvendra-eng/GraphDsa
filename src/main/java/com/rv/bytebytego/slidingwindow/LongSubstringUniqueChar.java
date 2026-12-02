package com.rv.bytebytego.slidingwindow;

import java.util.HashMap;
import java.util.Map;

public class LongSubstringUniqueChar {

    public int solve(String str) {

        int start = 0, ans = 0;
        Map<Character, Integer> map = new HashMap<>();

        for ( int idx = 0; idx < str.length(); idx++) {
            char key = str.charAt(idx);
            Integer value = map.get(key);
            if (value != null && value >= start) {
                ans = Math.max(ans, idx - start);
                start = value + 1;
            }
            ans = Math.max(ans, idx - start + 1);
            map.put(key, idx);
        }
        return ans;
    }
}
