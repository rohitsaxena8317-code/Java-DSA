package Strings;
// import java.util.*;

class firstUniqChar {

    /*
     * PROBLEM: First Unique Character in a String
     *
     * Given a string s, find the index of the first
     * non-repeating character.
     *
     * If no such character exists, return -1.
     *
     * Example:
     * s = "leetcode"
     * Output: 0
     *
     * Explanation:
     * 'l' appears only once, and its index is 0.
     *
     * Example:
     * s = "aabb"
     * Output: -1
     */


    /*
     * APPROACH 1: BRUTE FORCE (NESTED LOOPS)
     *
     * Idea:
     * For every character, check whether it appears
     * anywhere else in the string.
     *
     * 1. Traverse the string using i.
     *
     * 2. For each character, use j to compare it with
     *    every character in the string.
     *
     * 3. If the same character is found at a different
     *    index, set flag = true and stop the inner loop.
     *
     * 4. If flag remains false, the character is unique.
     *    Return its index i.
     *
     * 5. If no unique character is found, return -1.
     *
     * Time Complexity: O(n^2)
     * Auxiliary Space: O(1)
     *
     * Key Point:
     * i != j prevents a character from being considered
     * repeated because it matches itself.
     */


    /*
     * APPROACH 2: FREQUENCY ARRAY (TWO TRAVERSALS)
     *
     * Idea:
     * Count the frequency of every character first.
     *
     * 1. Create a frequency array of size 256.
     *
     * 2. Traverse the string and increment the frequency
     *    of each character.
     *
     * 3. Traverse the string again from left to right.
     *
     * 4. If freq[s.charAt(i)] == 1, return i because
     *    this is the first non-repeating character.
     *
     * 5. If no unique character exists, return -1.
     *
     * Time Complexity: O(n)
     * Auxiliary Space: O(1), since the array size is fixed.
     *
     * Key Point:
     * The second traversal preserves the original order
     * and guarantees that the first unique character is found.
     */


    /*
     * APPROACH 3: FIRST OCCURRENCE INDEX + FREQUENCY STATUS
     *
     * Idea:
     * Use an array to store the first index of each character
     * and mark repeated characters with -2.
     *
     * Array meanings:
     * -1 = Character has not appeared.
     * >= 0 = Character appeared exactly once; value is its index.
     * -2 = Character appeared more than once.
     *
     * 1. Initialize every array element to -1.
     *
     * 2. Traverse the string:
     *    - If the character is unseen, store its index.
     *    - Otherwise, mark it as -2.
     *
     * 3. Traverse the array and find the smallest index
     *    that is >= 0.
     *
     * 4. Return that index, or -1 if none exists.
     *
     * Time Complexity: O(n + 256) = O(n)
     * Auxiliary Space: O(1), since the array size is fixed.
     *
     * Key Point:
     * This approach combines the first occurrence index
     * with a special marker for repeated characters.
     */


    /*
     * OPTIMAL APPROACH: FREQUENCY ARRAY (TWO TRAVERSALS)
     *
     * Why this approach?
     * - Simple and easy to revise.
     * - Linear time complexity.
     * - Directly returns the first unique character's index.
     *
     * Time Complexity: O(n)
     * Auxiliary Space: O(1), since the array size is fixed.
     */

    public int firstUniqCharacter(String s) {

        int[] freq = new int[256];

        // First traversal: Count each character.
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }

        // Second traversal: Find the first unique character.
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i)] == 1) {
                return i;
            }
        }

        return -1;
    }
}

