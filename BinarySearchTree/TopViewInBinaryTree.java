package BinarySearchTree;


import java.util.ArrayList;
import java.util.Map;
import java.util.Queue;
import java.util.LinkedList;
import java.util.TreeMap;

/*
 * Problem: Top View of a Binary Tree
 *
 * Approach: BFS (Level Order Traversal) + TreeMap
 *
 * Intuition:
 * 1. Assign horizontal distance (hd) = 0 to the root.
 * 2. Left child gets hd - 1.
 * 3. Right child gets hd + 1.
 * 4. Use a Queue to traverse the tree level by level.
 * 5. Store only the FIRST node encountered at each hd.
 * 6. TreeMap sorts hd in ascending order, so the answer
 *    is returned from left to right.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

class TopView {

    class Pair {
        Node node;
        int hd;

        Pair(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    public ArrayList<Integer> topView(Node root) {

        ArrayList<Integer> topView = new ArrayList<>();

        if (root == null) {
            return topView;
        }

        // Stores horizontal distance -> first visible node value.
        TreeMap<Integer, Integer> map = new TreeMap<>();

        Queue<Pair> queue = new LinkedList<>();

        // Root starts at horizontal distance 0.
        queue.add(new Pair(root, 0));

        while (!queue.isEmpty()) {

            Pair pair = queue.poll();

            Node currNode = pair.node;
            int currHd = pair.hd;

            // Store only the first node at this horizontal distance.
            if (!map.containsKey(currHd)) {
                map.put(currHd, currNode.data);
            }

            // Left child: horizontal distance decreases by 1.
            if (currNode.left != null) {
                queue.add(new Pair(currNode.left, currHd - 1));
            }

            // Right child: horizontal distance increases by 1.
            if (currNode.right != null) {
                queue.add(new Pair(currNode.right, currHd + 1));
            }
        }

        // TreeMap returns horizontal distances from left to right.
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            topView.add(entry.getValue());
        }

        return topView;
    }
}


