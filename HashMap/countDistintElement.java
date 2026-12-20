package HashMap;
import java.util.*;

/*
Problem: Count Distinct Elements in an Array

Approach: Using HashSet

Idea:
1. Create an empty HashSet.
2. Traverse the array and add each element to the set.
3. HashSet automatically ignores duplicate elements.
4. Return the size of the set.

Example:
arr = [1, 2, 2, 3, 1]

Set = [1, 2, 3]
Answer = 3

Time Complexity: O(n) average
Space Complexity: O(n)

Note:
Arrays.asList(arr) does not convert a primitive int[]
into a list of individual Integer elements.
Use a loop to add elements to the HashSet.
*/

class Solution {
    public int countDistinct(int arr[]) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        return set.size();
    }
}

