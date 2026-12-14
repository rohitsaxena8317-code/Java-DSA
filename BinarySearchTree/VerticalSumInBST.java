package BinarySearchTree;
import java.util.*;

/*
 * Problem: Vertical Sum of a Binary Tree
 *
 * Approach: DFS + TreeMap
 *
 * Intuition:
 * 1. Assign horizontal distance (hd) = 0 to the root.
 * 2. For the left child, decrease hd by 1.
 * 3. For the right child, increase hd by 1.
 * 4. Store the sum of node values having the same hd in a TreeMap.
 * 5. TreeMap sorts keys in ascending order, so the sums are
 *    returned from the leftmost vertical line to the rightmost.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n) for TreeMap + O(h) recursion stack
 */

class VerticalSumInBST {

    // Stores the sum of node values for each horizontal distance.
    private void helper(TreeMap<Integer, Integer> map, Node root, int hd) {

        // Base case: no node to process.
        if (root == null) {
            return;
        }

        // Step 1: Traverse the left subtree.
        helper(map, root.left, hd - 1);

        // Step 2: Add the current node's value to its vertical sum.
        int previousSum = map.getOrDefault(hd, 0);
        map.put(hd, previousSum + root.data);

        // Step 3: Traverse the right subtree.
        helper(map, root.right, hd + 1);
    }

    public ArrayList<Integer> verticalSum(Node root) {

        // TreeMap maintains horizontal distances in sorted order.
        TreeMap<Integer, Integer> map = new TreeMap<>();

        // Root starts at horizontal distance 0.
        helper(map, root, 0);

        ArrayList<Integer> ans = new ArrayList<>();

        // Collect sums from leftmost to rightmost vertical line.
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            ans.add(entry.getValue());
        }

        return ans;
    }
}
