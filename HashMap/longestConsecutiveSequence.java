
package HashMap;

import java.util.*;

/*
Problem: Longest Consecutive Sequence

Given an unsorted array, find the length of the
longest sequence of consecutive integers.

Example:
Input:  [100, 4, 200, 1, 3, 2]
Output: 4

Explanation:
The longest consecutive sequence is [1, 2, 3, 4].
Its length is 4.


APPROACH: HashSet (Optimized)

Idea:
Store all elements in a HashSet for fast lookup.
Start counting only when the current element is the
first element of a consecutive sequence.

Steps:
1. Return 0 if the array is empty.
2. Insert all elements into a HashSet.
3. Traverse the HashSet.
4. If x - 1 exists, skip x because it is not the
   starting element of a sequence.
5. Otherwise, initialize curr = 1.
6. Check whether x + curr exists in the set.
   If it exists, increment curr.
7. Update max with the current sequence length.
8. Return max.


DRY RUN:

Input: [100, 4, 200, 1, 3, 2]

For x = 100:
99 is absent, so start a sequence.
Sequence: [100], length = 1.

For x = 4:
3 exists, so skip.

For x = 200:
199 is absent, so start a sequence.
Sequence: [200], length = 1.

For x = 1:
0 is absent, so start counting.
1 exists -> curr = 1
2 exists -> curr = 2
3 exists -> curr = 3
4 exists -> curr = 4
5 does not exist -> stop.

max = 4

For x = 2 and x = 3:
Their previous elements exist, so skip them.

Output: 4


JAVA CODE:
*/

class Solution {
    public int longestConsecutive(int[] nums) {

        if (nums.length == 0) return 0;

        HashSet<Integer> set = new HashSet<>();
        int max = 1;

        // Store all distinct elements
        for (int x : nums) {
            set.add(x);
        }

        // Find the beginning of each sequence
        for (int x : set) {

            // Start only if x - 1 is absent
            if (set.contains(x - 1) == false) {

                int curr = 1;

                // Count consecutive elements
                while (set.contains(x + curr)) {
                    curr++;
                }

                // Update the maximum length
                max = Math.max(max, curr);
            }
        }

        return max;
    }
}

/*
TIME COMPLEXITY: O(n) average
- Inserting elements into the HashSet: O(n).
- Each consecutive sequence is counted only from
  its starting element.

SPACE COMPLEXITY: O(n)
- The HashSet stores up to n distinct elements.

IMPORTANT POINTS:
1. HashSet provides O(1) average-time lookups.
2. Start counting only when x - 1 is absent.
3. Iterate over the set to avoid duplicate work.
4. Sorting is unnecessary.
5. Handle an empty array by returning 0.

KEY INSIGHT:
Count each consecutive sequence only once,
starting from its smallest element.
*/