package HashMap;
import java.util.*;

/*
Problem: Union of Two Arrays

Approach: Using HashSet

Idea:
1. Create an empty HashSet.
2. Traverse array a and add all elements to the set.
3. Traverse array b and add all elements to the same set.
4. HashSet automatically removes duplicates.
5. Convert the set into an ArrayList and return it.

Example:
a = [1, 2, 2, 3]
b = [2, 3, 4, 4]

After adding elements from both arrays:
Set = [1, 2, 3, 4]

Answer = [1, 2, 3, 4]
(Note: HashSet does not guarantee the order.)

Time Complexity: O(n + m) average
Space Complexity: O(n + m)

Key Points:
- Union contains all distinct elements from both arrays.
- HashSet automatically handles duplicate elements.
- new ArrayList<>(set) converts the set into an ArrayList.
- This approach is suitable when any order is accepted.
*/

class Solution {
    public static ArrayList<Integer> findUnion(int[] a, int[] b) {

        HashSet<Integer> set = new HashSet<>();

        for (int elem : a) {
            set.add(elem);
        }

        for (int elem : b) {
            set.add(elem);
        }

        return new ArrayList<>(set);
    }
}
