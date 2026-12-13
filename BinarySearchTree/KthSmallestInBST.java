package BinarySearchTree;

// Kth Smallest Element in a BST using Inorder Traversal
//
// Basic Idea:
// Inorder traversal of a BST visits nodes in ascending order.
// Count each visited node. When count == k, store its value.
//
// Time Complexity: O(n) in the worst case
// Space Complexity: O(h) recursion stack

   



public class KthSmallestInBST {

     int count = 0;
    int ans = -1;


    public class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    

    // Inorder traversal: Left -> Root -> Right
    private void helper(Node root, int k) {
        if (root == null || count >= k) {
            return;
        }

        helper(root.left, k);

        count++;

        if (count == k) {
            ans = root.data;
            return;
        }

        helper(root.right, k);
    }

    public int kthSmallest(Node root, int k) {
        count = 0;
        ans = -1;

        helper(root, k);

        return ans;
    }
    

    
}
