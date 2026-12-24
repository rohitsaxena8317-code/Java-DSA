package Strings;


class validAnagram {

    /*
     * PROBLEM: Valid Anagram
     *
     * Two strings are anagrams if they contain the same characters
     * with the same frequencies, regardless of order.
     *
     * Example:
     * s = "listen", t = "silent" -> true
     * s = "rat", t = "car"      -> false
     */


    /*
     * APPROACH 1: SORTING (BASIC APPROACH)
     *
     * Idea:
     * 1. If lengths differ, return false.
     * 2. Convert both strings to character arrays.
     * 3. Sort both arrays.
     * 4. Compare the sorted arrays.
     *
     * Time Complexity: O(n log n)
     * Auxiliary Space: Depends on the sorting implementation.
     *
     * This approach is easy to understand but requires sorting.
     */


    /*
     * APPROACH 2: CHARACTER FREQUENCY ARRAY (OPTIMAL FOR ASCII)
     *
     * Idea:
     * Each character has a frequency count.
     *
     * 1. If lengths differ, return false.
     * 2. For each index:
     *    - Increment the frequency of s.charAt(i).
     *    - Decrement the frequency of t.charAt(i).
     * 3. If every frequency is zero, the strings are anagrams.
     *
     * Why increment and decrement together?
     * If both strings contain the same characters with the same
     * frequencies, every increment is balanced by a decrement.
     *
     * Time Complexity: O(n + 256) = O(n), for a fixed-size array.
     * Auxiliary Space: O(1), because the array has fixed size 256.
     *
     * Important:
     * freq[256] supports character values from 0 through 255.
     * It is suitable only when the input character set is within
     * that range. For arbitrary Java UTF-16 characters, use an
     * array of size Character.MAX_VALUE + 1, or a HashMap.
     */

    public boolean isAnagram(String s, String t) {

        int n = s.length();
        int m = t.length();

        // Anagrams must have equal lengths.
        if (n != m) return false;

        // Count character frequencies.
        int[] freq = new int[256];

        for (int i = 0; i < n; i++) {
            freq[s.charAt(i)]++;
            freq[t.charAt(i)]--;
        }

        // Every frequency must balance to zero.
        for (int i = 0; i < 256; i++) {
            if (freq[i] != 0) {
                return false;
            }
        }

        return true;
    }
}
