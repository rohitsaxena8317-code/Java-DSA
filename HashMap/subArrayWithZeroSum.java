package HashMap;


import java.util.*;

/*
Problem: Subarray with 0 Sum
Goal: Check whether a subarray exists whose sum is equal to 0.

Approach: Prefix Sum + HashSet

Idea:
1. Create an empty HashSet to store prefix sums.
2. Initialize preSum = 0.
3. Traverse the array.
4. For each element, add it to the running prefix sum:
       preSum = preSum + arr[i]
5. If preSum == 0, a subarray from index 0 to i
   has sum 0. Return true.
6. If the same prefix sum already exists in the set,
   a subarray between the two occurrences has sum 0.
   Return true.
7. Otherwise, add the current prefix sum to the set.
8. If no such subarray is found, return false.

Example:
arr = [4, 2, -3, 1, 6]

i = 0, elem = 4
preSum = 4
4 is not present, so add 4.
Set = {4}

i = 1, elem = 2
preSum = 6
6 is not present, so add 6.
Set = {4, 6}

i = 2, elem = -3
preSum = 3
3 is not present, so add 3.
Set = {4, 6, 3}

i = 3, elem = 1
preSum = 4
4 is already present in the set.

Subarray between the two occurrences:
[2, -3, 1]

Sum = 2 + (-3) + 1 = 0

Answer = true

Time Complexity: O(n) average
Space Complexity: O(n)

Important:
- If preSum == 0, the subarray from index 0 to i
  has sum 0.
- If a prefix sum repeats, the elements between its
  occurrences have sum 0.
- Store prefix sums in a HashSet for efficient lookup.
- Works with positive, negative, and zero values.
*/

class Solution {
    public boolean subArrayExists(int arr[]) {

        HashSet<Integer> set = new HashSet<>();

        int preSum = 0;

        for (int i = 0; i < arr.length; i++) {

            preSum += arr[i];

            if (preSum == 0) {
                return true;
            }

            if (set.contains(preSum)) {
                return true;
            } else {
                set.add(preSum);
            }
        }

        return false;
    }
}
