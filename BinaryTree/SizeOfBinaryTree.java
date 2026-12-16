package BinaryTree;


/*
Problem: Count the Total Nodes in a Binary Tree

Approach: Recursion

Algorithm:
1. If root is null, return 0.
2. Recursively count the nodes in the left subtree.
3. Recursively count the nodes in the right subtree.
4. Return leftCount + rightCount + 1.
   (+1 counts the current root node)

Time Complexity: O(n)
- Every node is visited exactly once.

Space Complexity: O(h)
- Recursion stack, where h is the height of the tree.
- Worst case: O(n) for a skewed tree.
*/

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}

class Solution {

    public int getSize(Node root) {

        if (root == null) return 0;

        return getSize(root.left)
             + getSize(root.right)
             + 1;
    }
}
