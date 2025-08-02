package com.taller.challenge;

import java.util.HashSet;
import java.util.Set;

public class WithSetStrategy implements LengthOfLongestSubstringStrategy{

    public String solve(String s) {
        Set<Character> visited = new HashSet<>();
        int l = 0;
        int maxLenght = 0;
        for(int r = 0; r < s.length(); r++) {
            while(visited.contains(s.charAt(r))) {
                char lchar = s.charAt(l);
                visited.remove(lchar);
                l++;
            }
            visited.add(s.charAt(r));
            maxLenght = Math.max(maxLenght, 1 + r - l);
        }
        return String.valueOf(maxLenght);
    }
}
