
package Strings;
// import java.util.*;

class repeatedCharacter {

    /*
     * PROBLEM: Repeated Character
     *
     * Given a string S, find the index of the first character
     * that repeats in the string.
     *
     * If no character repeats, return -1.
     *
     * Example:
     * S = "geeksforgeeks"
     * Output: 0
     *
     * Explanation:
     * 'g' is the first character that appears again.
     * Its first occurrence is at index 0.
     */


    /*
     * APPROACH 1: BRUTE FORCE (NESTED LOOPS)
     *
     * Idea:
     * Check each character against the characters that follow it.
     *
     * 1. Use i to select a character.
     *
     * 2. Use j to traverse the string starting from i.
     *
     * 3. Count how many times S.charAt(i) appears.
     *
     * 4. If count > 1, return i because this is the first
     *    repeating character's index.
     *
     * 5. If no character repeats, return -1.
     *
     * Time Complexity: O(n^2)
     * Auxiliary Space: O(1)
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
     * 4. If count[S.charAt(i)] > 1, return i.
     *
     * 5. If no such character exists, return -1.
     *
     * Time Complexity: O(n)
     * Auxiliary Space: O(1), since the array size is fixed.
     *
     * Note:
     * This approach finds the answer in two traversals.
     */


    /*
     * APPROACH 3: FIRST OCCURRENCE INDEX ARRAY
     *
     * Idea:
     * Store the first occurrence index of every character.
     *
     * 1. Initialize the array with -1 to indicate that
     *    a character has not been seen yet.
     *
     * 2. Traverse the string from left to right.
     *
     * 3. If the character has not appeared before,
     *    store its current index.
     *
     * 4. If the character has already appeared,
     *    update res with the minimum of:
     *    - the current result
     *    - the character's first occurrence index
     *
     * 5. Return res, or -1 if no character repeats.
     *
     * Time Complexity: O(n)
     * Auxiliary Space: O(1), since the array size is fixed.
     *
     * Key Point:
     * Store the first index, not the frequency.
     */


    /*
     * APPROACH 4: RIGHT-TO-LEFT + VISITED ARRAY
     *
     * Idea:
     * Traverse the string from right to left.
     *
     * 1. Create a boolean array to track visited characters.
     *
     * 2. If a character has not been visited, mark it true.
     *
     * 3. If it has already been visited, update res = i.
     *
     * 4. Continue traversing because an earlier index
     *    may also contain a repeating character.
     *
     * 5. Return res, or -1 if no repetition is found.
     *
     * Time Complexity: O(n)
     * Auxiliary Space: O(1), since the array size is fixed.
     *
     * Key Point:
     * Traversing backward and updating res on every duplicate
     * eventually gives the smallest index of a repeating
     * character.
     */


    /*
     * APPROACH 5: FREQUENCY ARRAY (OPTIMAL)
     *
     * Idea:
     * Use the frequency array approach from Approach 2.
     *
     * 1. Count the frequency of every character.
     *
     * 2. Traverse the string again from left to right.
     *
     * 3. Return the first index whose character frequency
     *    is greater than 1.
     *
     * Why this approach?
     * - Simple to understand and revise.
     * - Linear time complexity.
     * - Finds the answer directly during the second traversal.
     *
     * Time Complexity: O(n)
     * Auxiliary Space: O(1), since the array size is fixed.
     */

    public int repeatingedCharacter(String S) {

        int[] count = new int[256];

        // Count the frequency of each character.
        for (int i = 0; i < S.length(); i++) {
            count[S.charAt(i)]++;
        }

        // Find the first repeating character.
        for (int i = 0; i < S.length(); i++) {

            if (count[S.charAt(i)] > 1) {
                return i;
            }
        }

        return -1;
    

}
}




