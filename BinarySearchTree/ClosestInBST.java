package BinarySearchTree;

/*
 * Problem: Minimum Difference in a BST
 *
 * Approach: Recursion
 *
 * Basic Idea:
 * 1. Calculate the absolute difference between k and the current node's value.
 * 2. Recursively find the minimum difference in the left subtree.
 * 3. Recursively find the minimum difference in the right subtree.
 * 4. Return the minimum of these three differences.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h) recursion stack, where h is the tree height.
 */

class MinDiffInBST {

    public int minDiff(Node root, int k) {

        // Base case: an empty subtree cannot provide a closer value.
        if (root == null) {
            return Integer.MAX_VALUE;
        }

        // Difference between the target and current node.
        int rootDiff = Math.abs(k - root.data);

        // Find the minimum difference in the left subtree.
        int left = minDiff(root.left, k);

        // Find the minimum difference in the right subtree.
        int right = minDiff(root.right, k);

        // Return the smallest difference found.
        return Math.min(rootDiff, Math.min(left, right));
    }
}