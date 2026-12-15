package BinarySearchTree;

import java.util.ArrayList;
import java.util.Map;
import java.util.Queue;
import java.util.LinkedList;
import java.util.TreeMap;

/*
 * Problem: Bottom View of a Binary Tree
 *
 * Approach: BFS (Level Order Traversal) + TreeMap
 *
 * Intuition:
 * 1. Assign horizontal distance (hd) = 0 to the root.
 * 2. Left child gets hd - 1.
 * 3. Right child gets hd + 1.
 * 4. Use a Queue to traverse the tree level by level.
 * 5. Update the value at every hd whenever a node is visited.
 * 6. The last processed node at each hd remains in the map.
 * 7. TreeMap sorts hd in ascending order, giving the answer
 *    from left to right.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

class BottomView {

    class Pair {
        Node node;
        int hd;

        Pair(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    public ArrayList<Integer> bottomView(Node root) {

        ArrayList<Integer> bottomView = new ArrayList<>();

        if (root == null) {
            return bottomView;
        }

        // Stores horizontal distance -> latest node value.
        TreeMap<Integer, Integer> map = new TreeMap<>();

        Queue<Pair> queue = new LinkedList<>();

        // Root starts at horizontal distance 0.
        queue.add(new Pair(root, 0));

        while (!queue.isEmpty()) {

            Pair pair = queue.poll();

            Node currNode = pair.node;
            int currHd = pair.hd;

            // Always update: the latest node replaces the previous value.
            map.put(currHd, currNode.data);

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
            bottomView.add(entry.getValue());
        }

        return bottomView;
    }
}


