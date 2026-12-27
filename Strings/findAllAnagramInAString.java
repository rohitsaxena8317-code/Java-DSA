


/*
Problem: Find All Anagrams in a String
LeetCode 438

Example:
s = "cbaebabacd"
p = "abc"

Output: [0, 6]


=========================================================
APPROACH 1: BASIC APPROACH (CHECK EVERY WINDOW)
=========================================================

Logic:
1. Generate every substring of length p.length().
2. Count the frequency of each character in the substring.
3. Decrease the frequency of each character in p.
4. If all 26 frequencies are zero, it is an anagram.
5. Add the substring's starting index to the result.

Code:

class Solution {

    private boolean areAnagram(String s, String p) {

        int[] freq = new int[26];

        // Add frequencies of substring s
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Subtract frequencies of pattern p
        for (int i = 0; i < p.length(); i++) {
            freq[p.charAt(i) - 'a']--;
        }

        // All frequencies must be zero
        for (int count : freq) {
            if (count != 0) return false;
        }

        return true;
    }

    public List<Integer> findAnagrams(String s, String p) {

        int n = s.length();
        int m = p.length();

        List<Integer> result = new ArrayList<>();

        if (m > n) return result;

        // Check every substring of length m
        for (int i = 0; i <= n - m; i++) {

            if (areAnagram(s.substring(i, i + m), p)) {
                result.add(i);
            }
        }

        return result;
    }
}

Time Complexity: O(n * m)
Auxiliary Space: O(1) for the fixed-size frequency array.


=========================================================
APPROACH 2: OPTIMIZED SLIDING WINDOW
=========================================================

Logic:
1. Create CT for the current window and CP for pattern p.
2. Build both frequency arrays for the first window.
3. Compare the arrays and add index 0 if they match.
4. Slide the window one position at a time:
   - Remove the outgoing character.
   - Add the incoming character.
   - Compare the frequency arrays.
5. Add the starting index whenever they match.

Code:

class Solution {

    private boolean areSame(int[] CT, int[] CP) {

        // Compare frequencies of all 26 letters
        for (int i = 0; i < 26; i++) {
            if (CT[i] != CP[i]) return false;
        }

        return true;
    }

    public List<Integer> findAnagrams(String s, String p) {

        int n = s.length();
        int m = p.length();

        List<Integer> result = new ArrayList<>();

        // No valid window if p is longer than s
        if (n < m) return result;

        int[] CT = new int[26];
        int[] CP = new int[26];

        // Build frequencies for the first window and p
        for (int i = 0; i < m; i++) {
            CT[s.charAt(i) - 'a']++;
            CP[p.charAt(i) - 'a']++;
        }

        // Check the first window
        if (areSame(CT, CP)) {
            result.add(0);
        }

        // Slide the window
        for (int i = m; i < n; i++) {

            // Remove the outgoing character
            CT[s.charAt(i - m) - 'a']--;

            // Add the incoming character
            CT[s.charAt(i) - 'a']++;

            // Starting index of the current window
            if (areSame(CT, CP)) {
                result.add(i - m + 1);
            }
        }

        return result;
    }
}

Time Complexity: O(26 * n) = O(n)
Auxiliary Space: O(1)


=========================================================
KEY REVISION POINTS
=========================================================

1. Window size = m = p.length().

2. Basic approach:
   Check every substring independently.

3. Sliding-window approach:
   Reuse the previous window's frequencies.

4. Outgoing character index = i - m.
   Incoming character index = i.
   Current window starting index = i - m + 1.

5. ch - 'a' maps lowercase letters to indices 0 to 25.

6. Both approaches assume lowercase English letters.

7. Interview strategy:
   Explain the basic approach first, then optimize it
   using a sliding window to achieve O(n) time.
*/ 
