package HashMap;
import java.util.*;

/*
Problem: Longest Span with Same Sum in Two Binary Arrays
Goal: Find the maximum length of a contiguous span whose sum
      is equal in both arrays.

==================================================
Approach 1: Brute Force
==================================================

Idea:
1. Fix the starting index i.
2. Initialize s1 = 0 and s2 = 0.
3. Traverse both arrays from index i using j.
4. Add a1[j] to s1 and a2[j] to s2.
5. If s1 == s2, both arrays have equal sums
   over the span from i to j.
6. Calculate the length:
       length = j - i + 1
7. Update the maximum length.
8. Return res after checking all spans.

Brute Force Code:

class Solution {
    public int equalSumSpan(int[] a1, int[] a2) {

        int n = a1.length;
        int res = 0;

        for (int i = 0; i < n; i++) {

            int s1 = 0;
            int s2 = 0;

            for (int j = i; j < n; j++) {

                s1 += a1[j];
                s2 += a2[j];

                if (s1 == s2) {
                    res = Math.max(res, j - i + 1);
                }
            }
        }

        return res;
    }
}

Time Complexity: O(n^2)
Space Complexity: O(1)

==================================================
Approach 2: Prefix Sum + HashMap (Optimized)
==================================================

Idea:
1. Create a temporary array:
       temp[i] = a1[i] - a2[i]

2. A span has equal sums in both arrays when:
       sum(a1) == sum(a2)

3. Rearranging:
       sum(a1) - sum(a2) == 0

   Therefore, the corresponding span in temp
   must have sum 0.

4. Create a HashMap to store:
       prefixSum -> earliest index where it occurs

5. Initialize:
       preSum = 0
       res = 0

6. Put (0, -1) in the map.
   This represents the prefix sum before index 0.

7. Traverse temp and calculate the running prefix sum:
       preSum += temp[i]

8. If preSum already exists in the map,
   the elements between the previous occurrence and i
   have sum 0.

   Calculate the span length:
       length = i - map.get(preSum)

   Update:
       res = Math.max(res, length)

9. Otherwise, store the current prefix sum and index.
   Keep only the earliest index to maximize the span.

10. Return res.

Example:
a1   = [0, 1, 0, 0, 0, 0]
a2   = [1, 0, 1, 0, 0, 1]
temp = [-1, 1, -1, 0, 0, -1]

Initially:
map = {0=-1}
preSum = 0
res = 0

i = 0:
preSum = -1
Not present; store (-1, 0).

i = 1:
preSum = 0
Already present at index -1.
Length = 1 - (-1) = 2.
res = 2.

i = 2:
preSum = -1
Already present at index 0.
Length = 2 - 0 = 2.
res = 2.

i = 3:
preSum = -1
Already present at index 0.
Length = 3 - 0 = 3.
res = 3.

i = 4:
preSum = -1
Already present at index 0.
Length = 4 - 0 = 4.
res = 4.

i = 5:
preSum = -2
Not present; store (-2, 5).

Answer = 4

The longest span is from index 1 to index 4.
Both arrays have sum 1 over this span.

Time Complexity: O(n) average
Space Complexity: O(n)

Important:
- The difference array converts the problem into
  finding the longest zero-sum subarray.
- temp[i] = a1[i] - a2[i].
- Equal sums mean the difference sum is 0.
- Store prefixSum -> earliest index, not frequency.
- Initialize map with (0, -1) to handle spans starting at index 0.
- Never overwrite an existing prefix sum's index.
- Use Math.max() to maintain the maximum span length.
*/

class Solution {
    public int equalSumSpan(int[] a1, int[] a2) {

        int[] temp = new int[a1.length];

        for (int i = 0; i < a1.length; i++) {
            temp[i] = a1[i] - a2[i];
        }

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        int preSum = 0;
        int res = 0;

        for (int i = 0; i < a1.length; i++) {

            preSum += temp[i];

            if (map.containsKey(preSum)) {
                res = Math.max(res, i - map.get(preSum));
            } else {
                map.put(preSum, i);
            }
        }

        return res;
    }
}
