
// Problem: Maximum Occurring Character
// Given a string of lowercase English letters, return the character
// with the highest frequency. If frequencies tie, return the
// lexicographically smallest character.

// Approach:
// 1. Use a frequency array of size 26 to count each character.
// 2. Traverse the string and update the character frequencies.
// 3. If the current frequency exceeds the maximum, update the answer.
// 4. If frequencies tie, choose the lexicographically smaller character.

class Solution {
    public char maxOccurringChar(String s) {
        int[] freq = new int[26];

        int maxFreq = 0;
        char ans = ' ';

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            int idx = curr - 'a';

            freq[idx]++;

            if (freq[idx] > maxFreq) {
                maxFreq = freq[idx];
                ans = curr;
            } else if (freq[idx] == maxFreq && curr < ans) {
                ans = curr;
            }
        }

        return ans;
    }
}

// Time Complexity: O(n)
// Auxiliary Space: O(1), because the frequency array has 26 entries.

