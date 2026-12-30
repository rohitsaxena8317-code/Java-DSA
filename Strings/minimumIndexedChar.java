
 // Problem: Minimum Index Character
 // Given strings s1 and s2, return the smallest index in s1
 // whose character is also present in s2. Return -1 if none exists.

 // Approach:
 // 1. Create an array of size 26 to store the first index of each character.
 // 2. Initialize all elements to -1, meaning the character is absent.
 // 3. Traverse s1 and store the first occurrence of each character.
 // 4. Traverse s2 and find the minimum stored index among common characters.
 // 5. If no common character is found, return -1.

 // Time Complexity: O(n + m), where n = s1.length(), m = s2.length()
 // Auxiliary Space: O(1), because the array has a fixed size of 26

import java.util.Arrays;

class MinimumIndexedChar {
    public int minIndexChar(String s1, String s2) {
        int[] count = new int[26];
        Arrays.fill(count, -1);

        // Store the first occurrence of each character in s1
        for (int i = 0; i < s1.length(); i++) {
            int idx = s1.charAt(i) - 'a';

            if (count[idx] == -1) {
                count[idx] = i;
            }
        }

        int minIdx = Integer.MAX_VALUE;

        // Find the minimum index of a common character
        for (int i = 0; i < s2.length(); i++) {
            int idx = s2.charAt(i) - 'a';

            if (count[idx] != -1) {
                minIdx = Math.min(minIdx, count[idx]);
            }
        }

        // Return -1 if no common character exists
        return minIdx == Integer.MAX_VALUE ? -1 : minIdx;
    }
}

