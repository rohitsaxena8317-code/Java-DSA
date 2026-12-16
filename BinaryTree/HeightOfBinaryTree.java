package BinaryTree;




/*
Approach: Recursion

Algorithm:
1. If root is null, return 0.
2. Recursively find the maximum depth of the left subtree.
3. Recursively find the maximum depth of the right subtree.
4. Return the maximum of both depths + 1 for the current node.

Time Complexity: O(n)
- Each node is visited exactly once.

Space Complexity: O(h)
- O(h) recursion stack, where h is the height of the tree.
- Worst case: O(n) for a skewed tree.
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

class MaxDepth {

    public int maxDepth(TreeNode root) {

        if (root == null) return 0;

        return Math.max(maxDepth(root.left), maxDepth(root.right)) + 1;
    }
}

