package HashMap;
import java.util.*;

/*
Problem: Maximum Frequency Elements

Approach: HashMap + Two Passes

Idea:
1. Use a HashMap to store the frequency of each element.
2. Traverse the map to find the maximum frequency.
3. If a new maximum frequency is found:
   - Reset total to 0.
   - Update maxFreq.
   - Add maxFreq to total.
4. If an element has the same frequency as maxFreq,
   add maxFreq to total.
5. Return total.

Example:
nums = [1, 2, 2, 3, 1, 4]

Frequency Map:
1 -> 2
2 -> 2
3 -> 1
4 -> 1

Maximum frequency = 2
Elements having maximum frequency = 1, 2

Answer = 2 + 2 = 4

Time Complexity: O(n) average
Space Complexity: O(n)

Note:
- map.getOrDefault(key, 0) returns the current
  frequency, or 0 if the key doesn't exist.
- map.entrySet() provides key-value pairs.
- Reset total whenever a new maximum frequency
  is found.
*/

class Solution {
    public int maxFrequencyElements(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int elem : nums) {
            map.put(elem, map.getOrDefault(elem, 0) + 1);
        }

        int total = 0;
        int maxFreq = 0;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                total = maxFreq;
            } else if (entry.getValue() == maxFreq) {
                total += maxFreq;
            }
        }

        return total;
    }
}

