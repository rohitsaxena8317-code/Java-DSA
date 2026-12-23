
package HashMap;


/*
Problem: Majority Element

The majority element is the element that appears more than n / 2 times
in the given array.

Example:
Input:  nums = [2, 2, 1, 1, 1, 2, 2]
Output: 2

--------------------------------------------------
Approach 1: Naive Approach (Brute Force)
--------------------------------------------------

Idea:
1. Pick each element of the array one by one.
2. Count how many times that element appears in the array.
3. If its frequency is greater than n / 2, return that element.

Dry Run:
For nums = [2, 2, 1, 1, 1, 2, 2]

- Pick 2 and count its occurrences.
- Frequency of 2 = 4.
- Since 4 > 7 / 2, return 2.

Time Complexity: O(n^2)
- For every element, we traverse the array to count its frequency.

Space Complexity: O(1)
- No extra data structure is required.

--------------------------------------------------
Approach 2: Better Approach (HashMap)
--------------------------------------------------

Idea:
1. Store each element and its frequency in a HashMap.
2. Traverse the array and update the frequency.
3. Traverse the HashMap and find the element whose frequency
   is greater than n / 2.

Time Complexity: O(n) average
Space Complexity: O(n)

--------------------------------------------------
Approach 3: Optimal Approach (Boyer-Moore Voting Algorithm)
--------------------------------------------------

Idea:
1. Maintain two variables: candidate and count.
2. If count becomes 0, select the current element as candidate.
3. If the current element equals candidate, increment count.
4. Otherwise, decrement count.
5. The final candidate is the majority element.

Intuition:
Different elements cancel each other's votes.
Since the majority element appears more than all other elements
combined, it cannot be completely cancelled out.

Dry Run:
nums = [2, 2, 1, 1, 1, 2, 2]

Element     Candidate     Count
   2             2          1
   2             2          2
   1             2          1
   1             2          0
   1             1          1
   2             1          0
   2             2          1

Final candidate = 2

Time Complexity: O(n)
- Only one traversal of the array is required.

Space Complexity: O(1)
- Only two variables are used.

Important:
This solution assumes that a majority element is guaranteed to exist.
If it is not guaranteed, verify the candidate with another traversal.
*/

class Solution {
    public int majorityElement(int[] nums) {

        int count = 0;
        int candidate = 0;

        // Find the majority element candidate
        for (int elem : nums) {

            // Choose a new candidate when no votes remain
            if (count == 0) {
                candidate = elem;
            }

            // Same element adds a vote; different element cancels a vote
            if (elem == candidate) {
                count++;
            } else {
                count--;
            }
        }

        return candidate;
    }
}
