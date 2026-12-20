package HashMap;
import java.util.*;

/*
Problem: Intersection of Two Arrays

Approach: HashSet + ArrayList

Idea:
1. Add all elements of nums1 to a HashSet.
   HashSet stores only unique elements.
2. Traverse nums2.
3. If an element exists in the set:
   - Add it to the ArrayList.
   - Remove it from the set to avoid duplicates.
4. Convert the ArrayList<Integer> into an int[] array.
5. Return the result array.

Example:
nums1 = [1, 2, 2, 3]
nums2 = [2, 2, 3, 4]

Initial Set = [1, 2, 3]

Traverse nums2:
2 -> Present, add to ans and remove from set.
2 -> Not present, ignore.
3 -> Present, add to ans and remove from set.
4 -> Not present, ignore.

ans = [2, 3]
Result = [2, 3]

Time Complexity: O(n + m) average
Space Complexity: O(n + m)

Important:
- HashSet prevents duplicates in nums1.
- Removing a matched element prevents duplicates in the answer.
- ArrayList<Integer> stores the result dynamically.
- Convert ArrayList<Integer> to int[] using a loop.
*/

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        HashSet<Integer> set = new HashSet<>();

        for (int elem : nums1) {
            set.add(elem);
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for (int elem : nums2) {
            if (set.contains(elem)) {
                ans.add(elem);
                set.remove(elem);
            }
        }

        int[] result = new int[ans.size()];

        for (int i = 0; i < result.length; i++) {
            result[i] = ans.get(i);
        }

        return result;
    }
}
