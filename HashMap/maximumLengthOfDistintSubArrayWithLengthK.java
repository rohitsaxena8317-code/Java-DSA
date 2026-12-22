
package HashMap;

import java.util.*;

/*
Problem: Maximum Sum of Distinct Subarrays With Length K

Goal:
Find the maximum sum among all subarrays of size k
such that every element in the subarray is distinct.

Example:
nums = [1, 5, 4, 2, 9, 9, 9]
k = 3

Output: 15

Explanation:
Window [1, 5, 4] -> All distinct, sum = 10
Window [5, 4, 2] -> All distinct, sum = 11
Window [4, 2, 9] -> All distinct, sum = 15
Window [2, 9, 9] -> Not distinct
Window [9, 9, 9] -> Not distinct

Maximum valid sum = 15


========================================================
APPROACH 1: BRUTE FORCE
========================================================

Idea:
1. Generate every subarray of size k.
2. For every window, create a new HashSet.
3. Add all k elements to the set.
4. Calculate the sum of the window.
5. If set.size() == k, all elements are distinct.
6. Update the maximum sum.

Why does set.size() == k work?
A window contains exactly k elements.
If its set also contains k elements, no duplicates exist.

Time Complexity: O(n * k)
Space Complexity: O(k) auxiliary space

Code:

class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        long maxSum = 0;

        // Generate every window of size k
        for (int i = 0; i <= nums.length - k; i++) {

            HashSet<Integer> set = new HashSet<>();
            long sum = 0;

            // Process the current window
            for (int j = i; j < i + k; j++) {

                set.add(nums[j]);
                sum += nums[j];
            }

            // Update answer only if all elements are distinct
            if (set.size() == k) {
                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }
}


========================================================
APPROACH 2: OPTIMIZED SLIDING WINDOW + HASHMAP
========================================================

Idea:
Instead of creating a new set and recalculating the sum
for every window, maintain the current window.

Maintain:
1. HashMap<Integer, Integer> map
   Stores the frequency of each element in the window.

2. long sum
   Stores the sum of the current window.

3. long maxSum
   Stores the maximum valid window sum.

Steps:

1. Build the first window of size k.
   - Add each element's frequency to the map.
   - Calculate the sum of the first window.

2. Check the first window.
   - If map.size() == k, all elements are distinct.
   - Update maxSum.

3. Slide the window one position to the right.

   Remove the outgoing element:
   - Decrease its frequency by 1.
   - If its frequency becomes 0, remove its key.
   - Subtract its value from sum.

   Add the incoming element:
   - Increase its frequency in the map.
   - Add its value to sum.

4. Check whether map.size() == k.
   - If true, update maxSum.
   - Otherwise, skip this window.

5. Return maxSum.

Time Complexity: O(n) average
Space Complexity: O(k) auxiliary space


========================================================
OPTIMIZED JAVA CODE
========================================================
*/

class MaximumSumDistinctWindow {

    public long maximumSubarraySum(int[] nums, int k) {

        // Stores element frequencies in the current window
        HashMap<Integer, Integer> map = new HashMap<>();

        // Sum of the current window
        long sum = 0;

        // Maximum sum among valid windows
        long maxSum = 0;

        // Step 1: Build the first window of size k
        for (int i = 0; i < k; i++) {

            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

            sum += nums[i];
        }

        // Step 2: Check the first window
        if (map.size() == k) {
            maxSum = sum;
        }

        // Step 3: Slide the window
        for (int i = k; i < nums.length; i++) {

            // Remove the outgoing element
            int outgoing = nums[i - k];

            map.put(outgoing, map.get(outgoing) - 1);

            // Remove the key if its frequency becomes zero
            if (map.get(outgoing) == 0) {
                map.remove(outgoing);
            }

            // Update the window sum
            sum -= outgoing;

            // Add the incoming element
            int incoming = nums[i];

            map.put(incoming, map.getOrDefault(incoming, 0) + 1);

            sum += incoming;

            // Check whether all k elements are distinct
            if (map.size() == k) {
                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }
}


/*
========================================================
DRY RUN
========================================================

nums = [1, 5, 4, 2, 9, 9, 9]
k = 3

Initial window:
[1, 5, 4]

Map = {1=1, 5=1, 4=1}
Sum = 10
Distinct count = 3
maxSum = 10


Window 2: [5, 4, 2]

Remove 1:
Map = {5=1, 4=1}
Sum = 9

Add 2:
Map = {5=1, 4=1, 2=1}
Sum = 11

Map size = 3
maxSum = 11


Window 3: [4, 2, 9]

Remove 5:
Map = {4=1, 2=1}
Sum = 6

Add 9:
Map = {4=1, 2=1, 9=1}
Sum = 15

Map size = 3
maxSum = 15


Window 4: [2, 9, 9]

Remove 4:
Map = {2=1, 9=2}
Sum = 20

Add 9:
Map = {2=1, 9=3}
Sum = 20

Map size = 2, not 3
Skip this window.


Final answer = 15


========================================================
IMPORTANT POINTS FOR REVISION
========================================================

1. Use a HashSet for the brute-force approach and a
   frequency HashMap for the optimized approach.

2. map.size() == k means all k elements are distinct.

3. When removing an element, decrease its frequency.
   Remove the key only when its frequency becomes zero.

4. The outgoing element's index is i - k.

5. The incoming element's index is i.

6. The first window must be checked separately because
   the sliding loop starts at i = k.

7. Initialize maxSum = 0 because the problem guarantees
   positive array elements.

8. Use long for the sum and maximum sum to avoid overflow.

9. Brute force recalculates each window from scratch.
   Sliding window updates only the two changed elements.

10. The optimized approach takes O(n) average time because
    HashMap insertions, lookups, and removals are O(1)
    on average.
*/
