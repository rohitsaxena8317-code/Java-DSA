package BinarySearchTree;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.LinkedList;
import java.util.TreeMap;
import java.util.Collections;

/*
 * Problem: Vertical Order Traversal of a Binary Tree
 *
 * Approach: BFS + TreeMap
 *
 * Pair stores:
 * 1. Node
 * 2. Row (level)
 * 3. Horizontal distance (hd / column)
 *
 * Rules:
 * 1. Columns are printed from left to right.
 * 2. Within each column, nodes are printed from top to bottom.
 * 3. If two nodes have the same row and column,
 *    their values must be sorted in ascending order.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

class VerticalTraversalOfBinaryTree {

    class Pair {
        TreeNode node;
        int row;
        int hd;

        Pair(TreeNode node, int row, int hd) {
            this.node = node;
            this.row = row;
            this.hd = hd;
        }
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {

        List<List<Integer>> verticalOrderTrav = new ArrayList<>();

        if (root == null) {
            return verticalOrderTrav;
        }

        Queue<Pair> queue = new LinkedList<>();

        // Column -> (Row -> Node values)
        TreeMap<Integer, TreeMap<Integer, ArrayList<Integer>>> map
                = new TreeMap<>();

        queue.add(new Pair(root, 0, 0));

        while (!queue.isEmpty()) {

            Pair pair = queue.poll();

            TreeNode curr = pair.node;
            int row = pair.row;
            int hd = pair.hd;

            // Create the column if it does not exist.
            map.putIfAbsent(hd, new TreeMap<>());

            // Create the row within this column if needed.
            map.get(hd).putIfAbsent(row, new ArrayList<>());

            // Store the current node's value.
            map.get(hd).get(row).add(curr.val);

            // Left child: next row, previous column.
            if (curr.left != null) {
                queue.add(new Pair(curr.left, row + 1, hd - 1));
            }

            // Right child: next row, next column.
            if (curr.right != null) {
                queue.add(new Pair(curr.right, row + 1, hd + 1));
            }
        }

        // Traverse columns from left to right.
        for (Map.Entry<Integer, TreeMap<Integer, ArrayList<Integer>>> colEntry
                : map.entrySet()) {

            ArrayList<Integer> columnValues = new ArrayList<>();

            // Traverse rows from top to bottom.
            for (Map.Entry<Integer, ArrayList<Integer>> rowEntry
                    : colEntry.getValue().entrySet()) {

                ArrayList<Integer> values = rowEntry.getValue();

                // Same row and column: sort values.
                Collections.sort(values);

                columnValues.addAll(values);
            }

            verticalOrderTrav.add(columnValues);
        }

        return verticalOrderTrav;
    }
}


