package BinarySearchTree;

import java.util.ArrayList;

/*
 * Problem: Find Common Elements in Two BSTs
 *
 * Approach: Inorder Traversal + Two Pointers
 *
 * Basic Idea:
 * 1. Perform inorder traversal of both BSTs.
 * 2. Store their elements in two sorted ArrayLists.
 * 3. Use two pointers to find common elements.
 * 4. If both values are equal, add the value and move both pointers.
 * 5. If the first value is smaller, move the first pointer.
 * 6. Otherwise, move the second pointer.
 *
 * Time Complexity: O(n + m)
 * Auxiliary Space: O(n + m) for the two lists,
 *                  excluding the output list.
 */

class CommonElementsInTwoBSTs {

    // Stores BST elements in sorted order.
    private void inOrder(Node root, ArrayList<Integer> sorted) {
        if (root == null) {
            return;
        }

        inOrder(root.left, sorted);
        sorted.add(root.data);
        inOrder(root.right, sorted);
    }

    public ArrayList<Integer> findCommon(Node r1, Node r2) {

        ArrayList<Integer> arr1 = new ArrayList<>();
        ArrayList<Integer> arr2 = new ArrayList<>();

        // Step 1: Convert both BSTs into sorted lists.
        inOrder(r1, arr1);
        inOrder(r2, arr2);

        ArrayList<Integer> result = new ArrayList<>();

        int i = 0, j = 0;
        int n = arr1.size(), m = arr2.size();

        // Step 2: Find common elements using two pointers.
        while (i < n && j < m) {

            if (arr1.get(i).equals(arr2.get(j))) {
                result.add(arr1.get(i));
                i++;
                j++;
            } else if (arr1.get(i) < arr2.get(j)) {
                i++;
            } else {
                j++;
            }
        }

        return result;
    }
}