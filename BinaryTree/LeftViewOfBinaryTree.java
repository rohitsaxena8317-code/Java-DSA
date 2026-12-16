package BinaryTree;


import java.util.*;

/*
Problem: Left View of a Binary Tree

Approach: Recursion (DFS)

Algorithm:
1. Start traversal from the root at level 1.
2. If root is null, return.
3. If maxLevel < level:
   - Add the current node's data to the result.
   - Update maxLevel = level.
4. Recursively traverse the left subtree first.
5. Then recursively traverse the right subtree.

Key Idea:
- The first node visited at each level is visible from the left.
- Traversing left before right ensures we visit the leftmost node first.

Time Complexity: O(n)
- Every node is visited at most once.

Space Complexity: O(h)
- Recursion stack, where h is the height of the tree.
- Worst case: O(n) for a skewed tree.
*/

class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = this.right = null;
    }
}

class LeftView {

    int maxLevel = 0;

    private void helper(Node root, int level, ArrayList<Integer> result) {

        if (root == null) return;

        if (maxLevel < level) {
            result.add(root.data);
            maxLevel = level;
        }

        helper(root.left, level + 1, result);
        helper(root.right, level + 1, result);
    }

    public ArrayList<Integer> leftView(Node root) {

        ArrayList<Integer> result = new ArrayList<>();

        maxLevel = 0;
        helper(root, 1, result);

        return result;
    }
}

