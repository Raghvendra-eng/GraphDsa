package com.rv.bytebytego.slidingwindow;

import java.util.HashMap;
import java.util.Map;

public class LongestUniformString {

    public int solve(String str, int k) {
        int ans = 0;
        Map<Character, Integer> map = new HashMap<>();
        for (int start = 0, end = 0; end < str.length(); end++) {
            char keyEnd = str.charAt(end);
            map.put(keyEnd, map.getOrDefault(keyEnd, 0) + 1);
            while (map.size() > (k +1)) {
                char keyStart = str.charAt(start);
                map.put(keyStart, map.get(keyStart) - 1);

                if (map.get(keyStart) == 0) map.remove(keyStart);
                start++;
            }
            ans = Math.max(ans, end - start + 1);
        }
        return ans;
    }
}
