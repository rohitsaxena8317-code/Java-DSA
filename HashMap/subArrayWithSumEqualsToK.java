package HashMap;
import java.util.*;

/*
Problem: Subarray Sum Equals K
Goal: Count the total number of contiguous subarrays whose sum equals k.

Approach: Prefix Sum + HashMap

Idea:
1. Create a HashMap to store:
       prefixSum -> frequency

2. Initialize:
       preSum = 0
       count = 0

3. Put (0, 1) in the map.
   This represents the empty prefix and handles subarrays
   starting from index 0.

4. Traverse the array and calculate the running prefix sum:
       preSum += nums[i]

5. Calculate the required previous prefix sum:
       remaining = preSum - k

6. If remaining exists in the map, add its frequency to count:
       count += map.get(remaining)

7. Update the frequency of the current prefix sum:
       map.put(preSum, map.getOrDefault(preSum, 0) + 1)

8. Return count after traversing the array.

Example:
nums = [1, 1, 1]
k = 2

Initially:
map = {0=1}
preSum = 0
count = 0

i = 0, elem = 1
preSum = 1
remaining = 1 - 2 = -1

-1 is not present in the map.
count = 0
Store prefix sum 1.

map = {0=1, 1=1}

i = 1, elem = 1
preSum = 2
remaining = 2 - 2 = 0

0 is present with frequency 1.
count = 0 + 1 = 1
Store prefix sum 2.

map = {0=1, 1=1, 2=1}

i = 2, elem = 1
preSum = 3
remaining = 3 - 2 = 1

1 is present with frequency 1.
count = 1 + 1 = 2
Store prefix sum 3.

Answer = 2

Valid subarrays:
[1, 1] at indices 0 to 1
[1, 1] at indices 1 to 2

Time Complexity: O(n) average
Space Complexity: O(n)

Important:
- Prefix sum = sum of elements from index 0 to i.
- Required previous prefix sum = preSum - k.
- Use HashMap because we need the frequency of each prefix sum.
- Add the frequency to count, not just 1.
- Initialize map with (0, 1) to handle subarrays starting at index 0.
- Update the current prefix sum frequency AFTER checking
  for matching previous prefix sums.
- Works with positive numbers, zeros, and negative numbers.
- Use containsKey(), not contains(), to check whether
  a key exists in a HashMap.
*/

class Solution {
    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int preSum = 0;
        int count = 0;

        map.put(0, 1);

        for (int i = 0; i < nums.length; i++) {

            preSum += nums[i];

            int remaining = preSum - k;

            if (map.containsKey(remaining)) {
                count += map.get(remaining);
            }

            map.put(preSum, map.getOrDefault(preSum, 0) + 1);
        }

        return count;
    }
}
