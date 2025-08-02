package com.taller.challenge;

import java.util.HashMap;
import java.util.Map;

public class WithMapStrategy implements LengthOfLongestSubstringStrategy{

    public String solve(String s) {
        Map<Character, Integer> visited = new HashMap<>();
        int l = 0;
        int maxLenght = 0;
        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            if (visited.containsKey(c)) {
                l = Math.max(l, visited.get(c) + 1);
            }
            visited.put(c, r);
            maxLenght = Math.max(maxLenght, 1 + r - l);
        }
        return String.valueOf(maxLenght);
    }
}
