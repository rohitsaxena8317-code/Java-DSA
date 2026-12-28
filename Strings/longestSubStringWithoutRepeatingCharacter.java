
import java.util.Arrays;

class longestSubStringWithooutRepeatingCharacter {

    /*
    ============================================================
    Approach 1: Brute Force Using Helper Method
    ============================================================

    Idea:
    - Generate every possible substring.
    - Use areSame() to check whether all characters are unique.
    - Update the maximum length for valid substrings.

    Time Complexity: O(n^3)
    Space Complexity: O(1)
    */

    /*
    private boolean areSame(String s, int st, int end) {

        boolean[] visited = new boolean[256];

        for (int i = st; i <= end; i++) {

            if (visited[s.charAt(i)]) {
                return false;
            }

            visited[s.charAt(i)] = true;
        }

        return true;
    }

    public int lengthOfLongestSubstring(String s) {

        int res = 0;

        for (int i = 0; i < s.length(); i++) {

            for (int j = i; j < s.length(); j++) {

                if (areSame(s, i, j)) {
                    res = Math.max(res, j - i + 1);
                }
            }
        }

        return res;
    }
    */


    /*
    ============================================================
    Approach 2: Improved Brute Force Using Visited Array
    ============================================================

    Idea:
    - Fix the starting index i.
    - Create a fresh visited array.
    - Extend the substring using j.
    - If a duplicate is found, break immediately.
    - Otherwise, mark the character and update the answer.

    Time Complexity: O(n^2)
    Space Complexity: O(1)
    */

    /*
    public int lengthOfLongestSubstring(String s) {

        int res = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {

            boolean[] visited = new boolean[256];

            for (int j = i; j < n; j++) {

                // Duplicate found: extending cannot fix it
                if (visited[s.charAt(j)]) {
                    break;
                }

                visited[s.charAt(j)] = true;

                res = Math.max(res, j - i + 1);
            }
        }

        return res;
    }
    */


    /*
    ============================================================
    Approach 3: Optimized Sliding Window Using Previous Index
    ============================================================

    Idea:
    - prev[ch] stores the last index where character ch appeared.
    - Initialize every entry to -1 (character not seen).
    - i represents the start of the current valid window.
    - j represents the current character's index.
    - If a repeated character appears inside the current window,
      move i to one position after its previous occurrence.
    - Math.max prevents i from moving backward.
    - Update the maximum window length at each step.

    Time Complexity: O(n)
    Space Complexity: O(1) for a fixed-size character array
    */

    public int lengthOfLongestSubstring(String s) {

        int n = s.length();

        int[] prev = new int[256];
        Arrays.fill(prev, -1);

        int i = 0;
        int res = 0;

        for (int j = 0; j < n; j++) {

            char ch = s.charAt(j);

            // Move the window start if ch was seen before
            i = Math.max(i, prev[ch] + 1);

            // Current window length
            int maxEnd = j - i + 1;

            // Update the longest valid substring length
            res = Math.max(res, maxEnd);

            // Store the latest index of this character
            prev[ch] = j;
        }

        return res;
    }
}
