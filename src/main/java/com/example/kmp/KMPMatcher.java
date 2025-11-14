package com.example.kmp;

import java.util.ArrayList;
import java.util.List;

public class KMPMatcher {

    /**
     * Computes the LPS (Longest Prefix Suffix) array.
     * LPS[i] stores the length of the longest proper prefix of the pattern
     * which is also a suffix for the substring pattern[0...i].
     *
     * This helps us avoid re-checking characters unnecessarily.
     */
    public int[] computeLPS(String pattern) {

        int m = pattern.length();
        int[] lps = new int[m];

        int len = 0;     // length of previous longest prefix-suffix
        int i = 1;       // LPS always starts from index 1

        while (i < m) {

            // If characters match, extend the prefix-suffix length
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            }

            // If characters do not match
            else {
                // If we still have previous matches, use the previous LPS value
                if (len != 0) {
                    len = lps[len - 1];
                }
                // If no previous matches, set LPS to 0 and move forward
                else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    /**
     * Performs the KMP search algorithm.
     * Searches for all occurrences of the pattern in the given text.
     *
     * Returns: A list of starting indices where the pattern is found.
     */
    public List<Integer> search(String text, String pattern) {

        List<Integer> matches = new ArrayList<>();

        // ===== FIX FOR EMPTY PATTERN =====
        if (pattern == null || pattern.isEmpty()) {
            System.out.println("Empty pattern. No matches possible.");
            return matches;
        }
        // =================================

        int n = text.length();
        int m = pattern.length();

        // Precompute LPS array for pattern
        int[] lps = computeLPS(pattern);

        int i = 0; // pointer for text
        int j = 0; // pointer for pattern

        System.out.println("==============================================");
        System.out.println("Searching for pattern: \"" + pattern + "\"");
        System.out.println("In text: \"" + text + "\"");
        System.out.println("==============================================");

        while (i < n) {

            // If characters match, advance both pointers
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }

            // If we have matched the full pattern
            if (j == m) {
                int pos = i - j;  // starting index of match
                matches.add(pos);
                System.out.println("Pattern found at index " + pos);

                // Reset j to continue searching
                j = lps[j - 1];
            }

            // If mismatch occurs AFTER some matches
            else if (i < n && pattern.charAt(j) != text.charAt(i)) {

                // Use the LPS array to skip unnecessary comparisons
                if (j != 0) {
                    j = lps[j - 1];
                }
                // If no characters matched, move to next text char
                else {
                    i++;
                }
            }
        }

        if (matches.isEmpty()) {
            System.out.println("No matches found.");
        }

        System.out.println("==============================================\n");
        return matches;
    }
}
