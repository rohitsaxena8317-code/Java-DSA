package BinarySearchTree;


// Basic Idea:
// In a BST, smaller values are on the left and larger values are on the right.
// Compare the key with the current node and search only the required subtree.
//
// Time Complexity: O(h), where h is the height of the BST.
// Space Complexity: O(h) due to recursion.

class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
public class SearchInBST {

      public static boolean search(Node root, int key) {

        // Base case: key not found
        if (root == null) {
            return false;
        }

        // Key found
        if (root.data == key) {
            return true;
        }

        // Search left subtree
        if (key < root.data) {
            return search(root.left, key);
        }

        // Search right subtree
        return search(root.right, key);
    }
    
}
