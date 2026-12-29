import java.util.*;
// Problem: Isomorphic Strings
//
// Two strings are isomorphic if every character in s can be
// mapped to exactly one character in t, and vice versa.
//
// Example:
// s = "egg", t = "add" -> true
// e -> a, g -> d
//
// s = "foo", t = "bar" -> false
// o would need to map to both a and r.
//
// s = "ab", t = "cc" -> false
// Both a and b would map to c.
//
// IMPORTANT:
// 1. One character cannot map to different characters.
// 2. Two different characters cannot map to the same character.
//
// ======================================================
// APPROACH 1: TWO HASHMAPS (Recommended)
// ======================================================
//
// sToT: maps characters from s to t.
// tToS: maps characters from t to s.
//
// We need both maps to check the mapping in both directions.
//
// Time: O(n) average
// Space: O(k), where k is the number of distinct characters.
//
// import java.util.HashMap;

class isomorphicString {
    public boolean isIsomorphic(String s, String t) {
        int n = s.length();

        if (n != t.length()) return false;

        HashMap<Character, Character> sToT = new HashMap<>();
        HashMap<Character, Character> tToS = new HashMap<>();

        for (int i = 0; i < n; i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);

            // Check whether a already maps to a different character
            if (sToT.containsKey(a) && sToT.get(a) != b) {
                return false;
            }

            // Check whether b already maps to a different character
            if (tToS.containsKey(b) && tToS.get(b) != a) {
                return false;
            }

            // Store both mappings
            sToT.put(a, b);
            tToS.put(b, a);
        }

        return true;
    }
}

// ======================================================
// APPROACH 2: TWO ARRAYS (ASCII characters only)
// ======================================================
//
// Instead of HashMaps, use arrays to store mappings.
// -1 means that the character has not been mapped yet.
//
// Time: O(n)
// Auxiliary Space: O(1), because the arrays have fixed size.
//
// NOTE: This version assumes characters are in the ASCII
// range 0-255. For all Java char values, use size 65536.

class SolutionArray {
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] sToT = new int[256];
        int[] tToS = new int[256];

        java.util.Arrays.fill(sToT, -1);
        java.util.Arrays.fill(tToS, -1);

        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);

            if (sToT[a] != -1 && sToT[a] != b) {
                return false;
            }

            if (tToS[b] != -1 && tToS[b] != a) {
                return false;
            }

            sToT[a] = b;
            tToS[b] = a;
        }

        return true;
    }
}
/*
### Quick revision

| Feature | Two HashMaps | Two arrays |
|---|---|---|
| Time | O(n) average | O(n) |
| Extra space | O(k) | O(1) for fixed-size arrays |
| Character support | Java `char` values | ASCII only in this version |
| Main advantage | Flexible and readable | Fast, fixed-size lookup |

**Interview takeaway:** Start with the two-HashMap solution. Remember to check both mappings before inserting the current pair.

 */
