package HashMap;
import java.util.*;

class Solution {

    /*
    Problem: More Than N/K Occurrences

    Count the elements that appear more than n / k times.

    Example:
    Input: arr = [30, 10, 20, 20, 20, 10, 40, 30, 30], k = 4
    Output: 2

    The elements 20 and 30 appear more than 9 / 4 = 2 times.

    --------------------------------------------------
    Approach 1: Naive Approach
    --------------------------------------------------

    Idea:
    1. Pick each element and count its frequency.
    2. If its frequency is greater than n / k, count it.
    3. Avoid counting duplicate elements multiple times.

    Time Complexity: O(n^2)
    Space Complexity: O(1) auxiliary space, excluding output.

    --------------------------------------------------
    Approach 2: Better Approach (HashMap)
    --------------------------------------------------

    Idea:
    1. Store the frequency of every element in a HashMap.
    2. Traverse the map and count elements whose frequency
       is greater than n / k.

    Time Complexity: O(n) average
    Space Complexity: O(n)

    --------------------------------------------------
    Approach 3: Optimal Approach
    Professor's Cancellation Approach
    --------------------------------------------------

    Observation:
    At most k - 1 distinct elements can appear more than n / k times.

    Phase 1: Find potential candidates.
    1. If the map contains the element, increase its count.
    2. Else if map size is less than k - 1, insert it with count 1.
    3. Otherwise, decrease all candidate counts by 1.
    4. Remove candidates whose counts become zero.

    Phase 2: Verify actual frequencies.
    1. Count the occurrences of the remaining candidates.
    2. Count candidates whose actual frequency is greater than n / k.

    Time Complexity: O(n * k)
    Space Complexity: O(k) auxiliary space, excluding output.

    For fixed k, Time Complexity: O(n).

    Important:
    The counts maintained during cancellation are not actual
    frequencies. Always verify the remaining candidates.
    */

    public int countOccurence(int[] arr, int k) {

        int n = arr.length;

        // Stores potential candidates and their cancellation counts
        HashMap<Integer, Integer> map = new HashMap<>();

        // Phase 1: Find potential candidates
        for (int elem : arr) {

            // Case 1: Element already exists in the map
            if (map.containsKey(elem)) {

                map.put(elem, map.get(elem) + 1);

            }

            // Case 2: Space is available for a new candidate
            else if (map.size() < k - 1) {

                map.put(elem, 1);

            }

            // Case 3: Cancel one occurrence of every candidate
            else {

                ArrayList<Integer> removeKeys = new ArrayList<>();

                for (Map.Entry<Integer, Integer> e : map.entrySet()) {

                    int newValue = e.getValue() - 1;

                    if (newValue == 0) {
                        removeKeys.add(e.getKey());
                    } else {
                        e.setValue(newValue);
                    }
                }

                // Remove zero-count candidates after traversal
                for (int key : removeKeys) {
                    map.remove(key);
                }
            }
        }

        // Phase 2: Count actual frequencies of remaining candidates
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int elem : arr) {

            if (map.containsKey(elem)) {
                freq.put(elem, freq.getOrDefault(elem, 0) + 1);
            }
        }

        // Count candidates whose actual frequency exceeds n / k
        int ans = 0;

        for (int candidate : map.keySet()) {

            if (freq.getOrDefault(candidate, 0) > n / k) {
                ans++;
            }
        }

        return ans;
    }
}

