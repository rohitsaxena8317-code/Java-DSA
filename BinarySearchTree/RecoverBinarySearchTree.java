package BinarySearchTree;



/*
 * Problem: Recover Binary Search Tree
 *
 * Two nodes of a BST have been swapped by mistake.
 * Recover the BST by swapping their values back.
 *
 * Approach: Inorder Traversal
 *
 * Basic Idea:
 * Inorder traversal of a valid BST gives a sorted sequence.
 * If two nodes are swapped, the sequence has one or two violations.
 *
 * 1. First violation: first = prev
 * 2. Every violation: second = root
 * 3. After traversal, swap first and second values.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h) recursion stack
 */

public class RecoverBinarySearchTree {

    static class Node {
        int val;
        Node left, right;

        Node(int val) {
            this.val = val;
        }
    }

    Node prev = null;
    Node first = null;
    Node second = null;

    private void helper(Node root) {
        if (root == null) return;

        // Visit left subtree
        helper(root.left);

        // Identify misplaced nodes
        if (prev != null && root.val < prev.val) {

            // First violation: previous node is misplaced
            if (first == null) {
                first = prev;
            }

            // Current node is the second misplaced node
            second = root;
        }

        // Update previous node
        prev = root;

        // Visit right subtree
        helper(root.right);
    }

    public void recoverTree(Node root) {
        // Reset variables
        prev = null;
        first = null;
        second = null;

        // Find the two misplaced nodes
        helper(root);

        // Swap their values
        if (first != null && second != null) {
            int temp = first.val;
            first.val = second.val;
            second.val = temp;
        }
    }
}

    

