package com.example.kmp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

/**
 * Unit tests for the KMPMatcher class.
 *
 * These tests cover:
 *  - A short-string test
 *  - A medium-length string test
 *  - A long-string test (required by assignment)
 *  - No-match scenarios
 *  - Multiple overlapping matches
 *
 * This ensures correct behavior of the KMP algorithm under
 * different input sizes and edge cases.
 */
public class KMPTest {

    // Create one matcher object for all tests
    KMPMatcher matcher = new KMPMatcher();

    /**
     * SHORT STRING TEST
     * Pattern 'bb' does not appear in 'aaaaa'.
     * Verifies correct handling of small inputs.
     */
    @Test
    public void testShortString() {
        List<Integer> result = matcher.search("aaaaa", "bb");
        assertTrue(result.isEmpty(), "Pattern 'bb' should not appear in 'aaaaa'.");
    }

    /**
     * MEDIUM LENGTH TEST
     * Standard KMP example: pattern appears once at index 10.
     */
    @Test
    public void testMediumString() {
        List<Integer> result = matcher.search("ababcabcabababd", "ababd");
        assertEquals(List.of(10), result, "Pattern should be found at index 10.");
    }

    /**
     * MULTIPLE MATCHES TEST
     * Tests overlapping occurrences.
     */
    @Test
    public void testMultipleMatches() {
        List<Integer> result = matcher.search("AAAAA", "AA");
        assertEquals(List.of(0, 1, 2, 3),
                result, "Pattern 'AA' should match at four overlapping positions.");
    }

    /**
     * LONG STRING TEST (REQUIRED BY ASSIGNMENT)
     * Creates a 10,004-character string:
     *   5000 × 'A' + "BABA" + 5000 × 'A'
     *
     * Pattern 'BABA' appears exactly once at index 5000.
     * This tests efficiency and ensures the algorithm works at scale.
     */
    @Test
    public void testLongString() {
        String text = "A".repeat(5000) + "BABA" + "A".repeat(5000);
        String pattern = "BABA";

        List<Integer> result = matcher.search(text, pattern);

        assertEquals(List.of(5000), result,
                "Pattern 'BABA' should appear once at index 5000 in long input.");
    }

    /**
     * EDGE CASE: Pattern longer than the text.
     * Expected: no matches.
     */
    @Test
    public void testPatternLongerThanText() {
        List<Integer> result = matcher.search("abc", "abcd");
        assertTrue(result.isEmpty(), "Pattern longer than text must return zero matches.");
    }

    /**
     * EDGE CASE: Empty pattern.
     * Empty pattern should return zero (your implementation's expected behavior).
     */
    @Test
    public void testEmptyPattern() {
        List<Integer> result = matcher.search("abc", "");
        assertTrue(result.isEmpty(), "Empty pattern must return zero matches.");
    }
}
