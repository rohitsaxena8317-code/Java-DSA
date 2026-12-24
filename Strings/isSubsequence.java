
package Strings;
// import java.util.*;


class isSubsequence {

    /*
     * PROBLEM: Is Subsequence
     *
     * Given two strings s and t, check whether s is a subsequence of t.
     *
     * A subsequence preserves character order but does not require
     * the characters to be adjacent.
     *
     * Example:
     * s = "ace", t = "abcde"
     * Output: true
     *
     * s = "aec", t = "abcde"
     * Output: false
     */


    /*
     * APPROACH 1: RECURSION
     *
     * Idea:
     * Compare the last characters of both strings.
     *
     * 1. If the characters match:
     *    Move backward in both strings.
     *
     * 2. If the characters do not match:
     *    Move backward only in t and search for s's character.
     *
     * 3. If m == 0:
     *    All characters of s have been matched, so return true.
     *
     * 4. If n == 0 while m > 0:
     *    t is exhausted before matching s, so return false.
     *
     * Time Complexity: O(n)
     * Auxiliary Space: O(n) due to recursion stack.
     *
     * Note:
     * n = t.length(), m = s.length()
     *
     * Recursive helper:
     *
     * private boolean helper(String t, String s, int n, int m) {
     *
     *     if (m == 0) return true;
     *
     *     if (n == 0) return false;
     *
     *     if (t.charAt(n - 1) == s.charAt(m - 1)) {
     *         return helper(t, s, n - 1, m - 1);
     *     } else {
     *         return helper(t, s, n - 1, m);
     *     }
     * }
     *
     * public boolean isSubsequence(String s, String t) {
     *     return helper(t, s, t.length(), s.length());
     * }
     */


    /*
     * APPROACH 2: TWO POINTERS (OPTIMAL)
     *
     * Idea:
     * i traverses string t.
     * j tracks the next character to match in string s.
     *
     * 1. If n < m, s cannot be a subsequence of t.
     *
     * 2. Traverse t using i.
     *
     * 3. If t.charAt(i) == s.charAt(j):
     *    Increment j because one more character is matched.
     *
     * 4. Stop when t is exhausted or all characters of s are matched.
     *
     * 5. If j == m, every character of s was matched in order.
     *
     * Time Complexity: O(n)
     * Auxiliary Space: O(1)
     */

    public boolean isSubsequenc(String s, String t) {

        int n = t.length();
        int m = s.length();

        // t must contain at least as many characters as s.
        if (n < m) return false;

        int j = 0;

        // i scans t; j tracks the next character in s.
        for (int i = 0; i < n && j < m; i++) {

            if (t.charAt(i) == s.charAt(j)) {
                j++;
            }
        }

        // All characters of s must be matched.
        return j == m;
    }
}

