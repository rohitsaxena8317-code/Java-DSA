package BinaryTree;


import java.util.*;

/*
Problem: Level Order Traversal of a Binary Tree

Approach: BFS using Queue and Null Marker

Algorithm:
1. If root is null, return an empty list.
2. Add root and a null marker to the queue.
3. Remove nodes from the queue and add their values to subLevel.
4. Add the left and right children of each node to the queue.
5. When curr == null:
   - Add subLevel to level.
   - If the queue is empty, stop.
   - Otherwise, add another null marker.
   - Create a new empty subLevel for the next level.

Time Complexity: O(n)
- Each node is processed exactly once.

Space Complexity: O(n)
- Queue and result list can store O(n) elements in the worst case.
*/

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class LevelOrderTraversal {

    private void helper(TreeNode root, List<Integer> subLevel,
                        List<List<Integer>> level) {

        Queue<TreeNode> queue = new LinkedList<>();

        queue.add(root);
        queue.add(null);

        while (!queue.isEmpty()) {

            TreeNode curr = queue.poll();

            if (curr == null) {

                level.add(subLevel);

                if (queue.isEmpty()) break;

                queue.add(null);
                subLevel = new ArrayList<>();
                continue;
            }

            subLevel.add(curr.val);

            if (curr.left != null) {
                queue.add(curr.left);
            }

            if (curr.right != null) {
                queue.add(curr.right);
            }
        }
    }

    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> level = new ArrayList<>();

        if (root == null) return level;

        List<Integer> subLevel = new ArrayList<>();

        helper(root, subLevel, level);

        return level;
    }
}

