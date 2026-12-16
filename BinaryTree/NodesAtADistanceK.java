package BinaryTree;

import java.util.*;

/*
Problem: Find all nodes at distance K from the root.

Approach: Recursive

Algorithm:
1. If root is null, return.
2. If k == 0:
   - Add the current node's data to the result.
   - Return, as the required distance is reached.
3. Recursively traverse the left subtree with k - 1.
4. Recursively traverse the right subtree with k - 1.

Time Complexity: O(n)
- In the worst case, every node is visited.

Space Complexity: O(h) auxiliary recursion stack,
                  where h is the height of the tree.
- O(n) for storing the result in the worst case.
*/

class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}

class KDistance {

    private void helper(Node root, int k, ArrayList<Integer> result) {

        if (root == null) return;

        if (k == 0) {
            result.add(root.data);
            return;
        }

        helper(root.left, k - 1, result);
        helper(root.right, k - 1, result);
    }

    public ArrayList<Integer> kdistance(Node root, int k) {

        ArrayList<Integer> result = new ArrayList<>();

        helper(root, k, result);

        return result;
    }
}

