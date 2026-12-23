package HashMap;
import java.util.*;

/*
Problem: Majority Element II

Find all elements that appear more than n / 3 times.

Example:
Input:  nums = [1, 2, 1, 1, 3, 2, 2]
Output: [1, 2]

--------------------------------------------------
Approach 1: Naive Approach (Brute Force)
--------------------------------------------------

Idea:
1. Pick each element one by one.
2. Count its frequency by traversing the entire array.
3. If its frequency is greater than n / 3, add it to the answer.
4. Avoid adding duplicate elements.

Time Complexity: O(n^2)
Space Complexity: O(1) auxiliary space, excluding the answer.

--------------------------------------------------
Approach 2: Better Approach (HashMap)
--------------------------------------------------

Idea:
1. Store the frequency of each element in a HashMap.
2. Traverse the array and update frequencies.
3. Traverse the HashMap and collect elements whose frequency
   is greater than n / 3.

Time Complexity: O(n) average
Space Complexity: O(n)

--------------------------------------------------
Approach 3: Optimal Approach
Boyer-Moore Voting Algorithm (Extended Version)
--------------------------------------------------

Important Observation:
There can be at most TWO majority elements appearing more than n / 3 times.

Why?
If there were three such elements, their combined frequency
would be greater than n, which is impossible.

Idea:
1. Maintain two candidates and their counts.
2. If an element matches candidate1, increment count1.
3. Else if it matches candidate2, increment count2.
4. If a candidate's count is zero, assign the current element to it.
5. Otherwise, decrement both counts.
6. After finding candidates, verify their actual frequencies.

Important:
The final candidates are not guaranteed to be valid.
We must count their actual occurrences before adding them to the answer.

Time Complexity: O(n)
- Two traversals of the array.

Space Complexity: O(1) auxiliary space,
excluding the output list.
*/

class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int n = nums.length;

        int candidate1 = 0;
        int candidate2 = 0;

        int count1 = 0;
        int count2 = 0;

        // Phase 1: Find the two possible candidates
        for (int elem : nums) {

            if (elem == candidate1) {
                count1++;
            } else if (elem == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = elem;
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = elem;
                count2 = 1;
            } else {
                // Cancel one vote from both candidates
                count1--;
                count2--;
            }
        }

        // Phase 2: Verify the actual frequencies
        count1 = 0;
        count2 = 0;

        for (int elem : nums) {
            if (elem == candidate1) {
                count1++;
            } else if (elem == candidate2) {
                count2++;
            }
        }

        // Collect the valid majority elements
        List<Integer> ans = new ArrayList<>();

        if (count1 > n / 3) {
            ans.add(candidate1);
        }

        if (count2 > n / 3) {
            ans.add(candidate2);
        }

        return ans;
    }
}
