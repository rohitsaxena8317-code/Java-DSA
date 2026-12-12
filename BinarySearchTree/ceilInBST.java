package BinarySearchTree;

/*
 * Ceil in BST
 *
 * Definition:
 * Ceil is the smallest value greater than or equal to x.
 *
 * Algorithm:
 * 1. Initialize ceil = -1 and curr = root.
 * 2. If curr.data == x, return x.
 * 3. If curr.data < x, move right.
 * 4. Otherwise, update ceil = curr.data and move left.
 * 5. Return ceil.
 *
 * Time Complexity: O(h), worst case O(n)
 * Auxiliary Space: O(1)
 */

public class ceilInBST {

    int findCeil(Node root, int x) {
        int ceil = -1;
        Node curr = root;

        while (curr != null) {
            if (curr.data == x) return x;

            if (curr.data < x) {
                curr = curr.right;
            } else {
                ceil = curr.data;
                curr = curr.left;
            }
        }

        return ceil;
    }
    
}
