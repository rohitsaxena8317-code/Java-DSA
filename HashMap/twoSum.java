package HashMap;
import java.util.*;

/*
Problem: Two Sum
Goal: Check whether two elements have a sum equal to target.

Approach: HashSet

Idea:
1. Create an empty HashSet.
2. Traverse the array.
3. For each element, calculate its complement:
       complement = target - elem
4. If the complement already exists in the set,
   a valid pair is found. Return true.
5. Otherwise, add the current element to the set.
6. If no pair is found after traversal, return false.

Example:
arr = [2, 7, 11, 15]
target = 9

elem = 2
complement = 9 - 2 = 7
Set = {}

7 is not present, so add 2.

elem = 7
complement = 9 - 7 = 2
2 is present in the set.

Answer = true

Time Complexity: O(n) average
Space Complexity: O(n)

Important:
- Check for the complement BEFORE adding the current element.
- This ensures that two different array positions are used.
- Works with negative numbers and duplicate values.
*/

class Solution {
    boolean twoSum(int arr[], int target) {

        HashSet<Integer> set = new HashSet<>();

        for (int elem : arr) {

            if (set.contains(target - elem)) {
                return true;
            } else {
                set.add(elem);
            }
        }

        return false;
    }
}

