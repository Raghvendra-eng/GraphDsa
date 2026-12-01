package com.rv.bytebytego.slidingwindow;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class SubstringAnagram {

    public int solve(String s, String t) {
        int ans = 0;
        if (s.length() < t.length()) return 0;
        char []chatT = t.toCharArray();
        Arrays.sort(chatT);
        t = String.valueOf(chatT);

        for(int start = 0, end = t.length() - 1; end < s.length(); start++, end++) {
            char []sub = s.substring(start, end+1).toCharArray();
            Arrays.sort(sub);
            if (t.equals(String.valueOf(sub))) {
                ans++;
            }
        }
        return ans;
    }

    public int solve1(String s, String t) {
        if (s.length() < t.length())
            return 0;
        int ans = 0;
        Map<Character, Integer> mapT = new HashMap<>();
        Map<Character, Integer> mapSub = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            mapT.put(t.charAt(i), mapT.getOrDefault(t.charAt(i), 0) + 1);
            mapSub.put(s.charAt(i), mapSub.getOrDefault(s.charAt(i), 0) + 1);
        }
        if (isEqual(mapT, mapSub)) ans++;

        for(int start = 1, end = t.length(); end < s.length(); start++, end++) {
            mapSub.put(s.charAt(end), mapSub.getOrDefault(s.charAt(end), 0) + 1); // add char at index end
            mapSub.put(s.charAt(start-1), mapSub.get(s.charAt(start - 1)) - 1); // reduce count by 1 for char at index start - 1
            if (mapSub.get(s.charAt(start - 1)) == 0) mapSub.remove(s.charAt(start - 1));
            if (isEqual(mapT, mapSub)) ans++;
        }
        return ans;
    }

    private boolean isEqual(Map<Character, Integer> mapT, Map<Character, Integer> mapSub) {
        if (mapT.size() != mapSub.size()) return false;
        Iterator<Character> itr = mapT.keySet().iterator();
        while (itr.hasNext()) {
            Character key = itr.next();
            if (mapT.get(key) != mapSub.get(key)) return false;
        }
        return true;
    }
}
