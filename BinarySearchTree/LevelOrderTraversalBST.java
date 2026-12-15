package BinarySearchTree;

import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;

/*
 * Problem: Level Order Traversal of a BST
 *
 * Approach: Breadth-First Search (BFS) using Queue
 *
 * Basic Idea:
 * 1. Add the root node to the queue.
 * 2. While the queue is not empty:
 *    - Remove the front node.
 *    - Add its value to the result.
 *    - Add its left child if it exists.
 *    - Add its right child if it exists.
 * 3. Return the result.
 *
 * Important:
 * Always process curr.left and curr.right,
 * not root.left and root.right.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class LevelOrderTraversal {

    static ArrayList<Integer> levelOrder(Node root) {

        ArrayList<Integer> result = new ArrayList<>();

        // Handle an empty tree.
        if (root == null) {
            return result;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {

            Node curr = queue.poll();

            // Store the current node's value.
            result.add(curr.data);

            // Add the left child to the queue.
            if (curr.left != null) {
                queue.add(curr.left);
            }

            // Add the right child to the queue.
            if (curr.right != null) {
                queue.add(curr.right);
            }
        }

        return result;
    }
}