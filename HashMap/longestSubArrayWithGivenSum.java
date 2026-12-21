package HashMap;
import java.util.*;

/*
Problem: Longest Subarray with Sum K
Goal: Find the maximum length of a contiguous subarray whose sum equals k.

Approach: Prefix Sum + HashMap

Idea:
1. Create a HashMap to store:
       prefixSum -> earliest index where it occurs

2. Initialize:
       preSum = 0
       res = 0

3. Traverse the array and calculate the running prefix sum:
       preSum += arr[i]

4. If preSum == k, the subarray from index 0 to i
   has sum k. Its length is i + 1.
   Update res = i + 1.

5. Calculate the required previous prefix sum:
       remaining = preSum - k

6. If remaining exists in the map, a subarray with sum k
   exists between the stored index + 1 and the current index.
   Its length is:
       i - map.get(remaining)

   Update the maximum length:
       res = Math.max(res, i - map.get(remaining))

7. If the current prefix sum is not already in the map,
   store its index:
       map.put(preSum, i)

   Keep only the earliest index because it produces
   the longest possible subarray.

8. Return res after traversing the array.

Example:
arr = [1, 2, 1, 1, 1, 3]
k = 3

Initially:
preSum = 0
res = 0
map = {}

i = 0, elem = 1
preSum = 1
preSum != k
Store (1, 0)
res = 0

i = 1, elem = 2
preSum = 3
preSum == k
Length = i + 1 = 2
res = 2
Store (3, 1)

i = 2, elem = 1
preSum = 4
remaining = 4 - 3 = 1
Prefix sum 1 exists at index 0.
Length = 2 - 0 = 2
res = max(2, 2) = 2
Store (4, 2)

i = 3, elem = 1
preSum = 5
remaining = 5 - 3 = 2
Prefix sum 2 is not present.
Store (5, 3)
res = 2

i = 4, elem = 1
preSum = 6
remaining = 6 - 3 = 3
Prefix sum 3 exists at index 1.
Length = 4 - 1 = 3
res = max(2, 3) = 3
Store (6, 4)

i = 5, elem = 3
preSum = 9
remaining = 9 - 3 = 6
Prefix sum 6 exists at index 4.
Length = 5 - 4 = 1
res = max(3, 1) = 3
Store (9, 5)

Answer = 3

One longest valid subarray is [1, 1, 1].

Time Complexity: O(n) average
Space Complexity: O(n)

Important:
- The map stores prefixSum -> earliest index, NOT frequency.
- Search for preSum - k to find a valid previous prefix sum.
- Store the current preSum, not preSum - k.
- Never overwrite an existing prefix sum's index.
- If preSum == k, the subarray starts at index 0,
  so its length is i + 1.
- Use Math.max() to keep the maximum length found.
- Works with positive numbers, zeros, and negative numbers.
*/

class Solution {
    public int longestSubarray(int[] arr, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int res = 0;
        int preSum = 0;

        for (int i = 0; i < arr.length; i++) {

            preSum += arr[i];

            if (preSum == k) {
                res = i + 1;
            }

            if (!map.containsKey(preSum)) {
                map.put(preSum, i);
            }

            if (map.containsKey(preSum - k)) {
                res = Math.max(res, i - map.get(preSum - k));
            }
        }

        return res;
    }
}