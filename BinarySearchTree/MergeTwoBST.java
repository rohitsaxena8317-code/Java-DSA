package BinarySearchTree;

import java.util.ArrayList;

/*
 * Problem: Merge Two BSTs
 *
 * Approach: Inorder Traversal + Two-Pointer Merge
 *
 * Basic Idea:
 * 1. Perform inorder traversal of both BSTs.
 * 2. Store the elements in two ArrayLists.
 *    Inorder traversal of a BST gives sorted elements.
 * 3. Use two pointers to merge both sorted lists.
 * 4. Add any remaining elements from either list.
 *
 * Time Complexity: O(n + m)
 * Auxiliary Space: O(n + m) for the two lists,
 *                  excluding the output list.
 */

class MergeTwoBSTs {

    // Stores BST elements in sorted order.
    private void inOrder(Node root, ArrayList<Integer> sorted) {
        if (root == null) {
            return;
        }

        inOrder(root.left, sorted);
        sorted.add(root.data);
        inOrder(root.right, sorted);
    }

    public ArrayList<Integer> merge(Node r1, Node r2) {

        ArrayList<Integer> arr1 = new ArrayList<>();
        ArrayList<Integer> arr2 = new ArrayList<>();

        // Step 1: Convert both BSTs into sorted lists.
        inOrder(r1, arr1);
        inOrder(r2, arr2);

        ArrayList<Integer> result = new ArrayList<>();

        int i = 0, j = 0;
        int n = arr1.size(), m = arr2.size();

        // Step 2: Merge the two sorted lists.
        while (i < n && j < m) {

            if (arr1.get(i) <= arr2.get(j)) {
                result.add(arr1.get(i));
                i++;
            } else {
                result.add(arr2.get(j));
                j++;
            }
        }

        // Step 3: Add remaining elements from the first list.
        while (i < n) {
            result.add(arr1.get(i));
            i++;
        }

        // Step 4: Add remaining elements from the second list.
        while (j < m) {
            result.add(arr2.get(j));
            j++;
        }

        return result;
    }
}