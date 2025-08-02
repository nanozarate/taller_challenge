package com.taller.challenge;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LengthOfLongestSubstringStrategyTest {

    @Nested
    @DisplayName("WithMapStrategy tests")
    class WithMapStrategyTest {
        @Test
        void testWithMap() {
            runTest(new WithMapStrategy());
        }
    }

    @Nested
    @DisplayName("WithSetStrategy tests")
    class WithSetStrategyTest {
        @Test
        void testWithSet() {
            runTest(new WithSetStrategy());
        }
    }

    private void runTest(LengthOfLongestSubstringStrategy strategy) {
        assertEquals("6", strategy.solve("ABDEFGABEF"));
        assertEquals("1", strategy.solve("BBBB"));
        assertEquals("7", strategy.solve("GEEKSFORGEEKS"));
        assertEquals("3", strategy.solve("abcabcbb"));
        assertEquals("0", strategy.solve(""));
        assertEquals("1", strategy.solve("a"));
        assertEquals("2", strategy.solve("abba"));
    }
}

