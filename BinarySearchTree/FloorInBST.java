package BinarySearchTree;

/*
 * Floor in BST
 *
 * Approach:
 * Find the largest value less than or equal to k.
 *
 * Algorithm:
 * 1. Initialize floor = -1 and curr = root.
 * 2. If curr.data == k, return k.
 * 3. If curr.data < k, update floor and move right.
 * 4. Otherwise, move left.
 * 5. Return floor.
 *
 * Time Complexity: O(h), worst case O(n)
 * Auxiliary Space: O(1)
 */
public class FloorInBST {

       public int findMaxFork(Node root, int k) {
        int floor = -1;
        Node curr = root;

        while (curr != null) {
            if (curr.data == k) {
                return k;
            }

            if (curr.data < k) {
                floor = curr.data;
                curr = curr.right;
            } else {
                curr = curr.left;
            }
        }

        return floor;
    }
    
}
