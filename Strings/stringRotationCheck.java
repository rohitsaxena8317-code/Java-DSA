
// Problem: Check whether s2 is a rotation of s1.
//
// Example:
// s1 = "abcd", s2 = "cdab" -> true
// s1 + s1 = "abcdabcd"
// Since "cdab" exists inside "abcdabcd", it is a rotation.
//
// Approach 1: Concatenation + indexOf() [Simple Approach]
//
// 1. Both strings must have equal lengths.
// 2. Concatenate s1 with itself.
// 3. Check whether s2 exists in the concatenated string.
//
// Code:
// if (s1.length() != s2.length()) return false;
// return (s1 + s1).indexOf(s2) >= 0;
//
// Time: Depends on Java's indexOf() implementation.
// Space: O(n) for the concatenated string.
//
// -------------------------------------------------------
//
// Approach 2: KMP (Knuth-Morris-Pratt) [Optimized Approach]
//
// Idea:
// Search for s2 inside s1 + s1 using KMP.
//
// Why s1 + s1?
// Every rotation of s1 appears as a substring of s1 + s1.
//
// Example:
// s1 = "abcd"
// s1 + s1 = "abcdabcd"
// s2 = "cdab" -> found -> true
//
// IMPORTANT:
// 1. Build LPS using s2 (the pattern), NOT the text.
// 2. Search for s2 inside text = s1 + s1.
// 3. On mismatch, use LPS to avoid repeating comparisons.
//
// LPS = Longest Proper Prefix which is also a Suffix.
//
// Example:
// Pattern: a b a b
// Index:   0 1 2 3
// LPS:     0 0 1 2
//
// Time Complexity: O(n)
// Auxiliary Space: O(n) for the LPS array.
// The concatenated text also uses O(n) space.

class stringRotationCheck {
    public boolean areRotations(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        // Rotations must have equal lengths
        if (n != m) return false;

        String text = s1 + s1;
        n = text.length();

        // Step 1: Build LPS for pattern s2
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        while (i < m) {
            if (s2.charAt(i) == s2.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        // Step 2: Search for s2 in text using KMP
        i = 0;
        int j = 0;

        while (i < n) {
            if (text.charAt(i) == s2.charAt(j)) {
                i++;
                j++;
            }

            if (j == m) {
                return true;
            } else if (i < n && text.charAt(i) != s2.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return false;
    }
}

/* 
### Quick revision

- **Simple approach:** `(s1 + s1).indexOf(s2)`
- **KMP approach:** Build LPS for `s2`, then search in `s1 + s1`.
- **Length check:** Required before searching.
- **Most common mistake:** Building LPS from `text` instead of `s2`.
- **When to use KMP:** When you need guaranteed linear-time pattern matching.
*/

