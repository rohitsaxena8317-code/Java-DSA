package HashMap;
import java.util.*;

/*
Problem: Contiguous Array
Goal: Find the maximum length of a contiguous subarray
       containing an equal number of 0s and 1s.

==================================================
Approach 1: Brute Force
==================================================

Idea:
1. Fix the starting index i.
2. Initialize zeros = 0 and ones = 0.
3. Traverse the array from index i using j.
4. If nums[j] == 0, increment zeros.
5. If nums[j] == 1, increment ones.
6. Whenever zeros == ones, calculate the length:
       length = j - i + 1
7. Update the maximum length.
8. Return the maximum length after checking all subarrays.

Time Complexity: O(n^2)
Space Complexity: O(1)

Brute Force Code:

class Solution {
    public int findMaxLength(int[] nums) {

        int res = 0;

        for (int i = 0; i < nums.length; i++) {

            int zeros = 0;
            int ones = 0;

            for (int j = i; j < nums.length; j++) {

                if (nums[j] == 0) zeros++;
                if (nums[j] == 1) ones++;

                if (zeros == ones) {
                    res = Math.max(res, j - i + 1);
                }
            }
        }

        return res;
    }
}

==================================================
Approach 2: Prefix Sum + HashMap (Optimized)
==================================================

Idea:
1. Replace every 0 with -1.
   Keep every 1 unchanged.

2. Now, a subarray contains equal numbers of 0s and 1s
   if and only if its sum equals 0.

3. Create a HashMap to store:
       prefixSum -> earliest index where it occurs

4. Initialize:
       preSum = 0
       res = 0

5. Store (0, -1) in the map.
   This represents the prefix sum before index 0
   and handles subarrays starting at index 0.

6. Traverse the array and calculate the running prefix sum.

7. If the current prefix sum already exists in the map,
   the subarray between the previous occurrence and
   the current index has sum 0.

   Calculate its length:
       length = i - map.get(preSum)

   Update:
       res = Math.max(res, length)

8. If the prefix sum has never appeared before,
   store its earliest index:
       map.put(preSum, i)

9. Return res.

Example:
nums = [0, 1, 0]

After replacing 0 with -1:
nums = [-1, 1, -1]

Initially:
map = {0=-1}
preSum = 0
res = 0

i = 0:
preSum = -1
-1 is not present.
Store (-1, 0).
res = 0

i = 1:
preSum = 0
0 already exists at index -1.
Length = 1 - (-1) = 2.
res = 2

i = 2:
preSum = -1
-1 already exists at index 0.
Length = 2 - 0 = 2.
res = 2

Answer = 2

Time Complexity: O(n) average
Space Complexity: O(n)

Important:
- Replace 0 with -1 so equal numbers of 0s and 1s
  become a zero-sum subarray.
- Store prefixSum -> earliest index, not frequency.
- Initialize the map with (0, -1), not (0, 1).
- Never overwrite an existing prefix sum's index.
- If the same prefix sum appears twice, the sum between
  those positions is 0.
- Use Math.max() to keep the longest valid length.
*/

class Solution {
    public int findMaxLength(int[] nums) {

        int n = nums.length;

        // Convert 0 to -1
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                nums[i] = -1;
            }
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        // Prefix sum before the array starts
        map.put(0, -1);

        int res = 0;
        int preSum = 0;

        for (int i = 0; i < n; i++) {

            preSum += nums[i];

            if (map.containsKey(preSum)) {

                res = Math.max(res, i - map.get(preSum));

            } else {

                map.put(preSum, i);
            }
        }

        return res;
    }
}
