package BinaryTree;


import java.util.*;

/*
Approach: Recursion

Algorithm:
1. If root is null, return.
2. Recursively traverse the left subtree.
3. Recursively traverse the right subtree.
4. Add the current node's value to the result list.

Postorder Traversal: Left -> Right -> Root

Time Complexity: O(n)
- Each node is visited exactly once.

Space Complexity: O(n)
- O(n) for storing the result list.
- O(h) for the recursion stack, where h is the height of the tree.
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

class PostOrderTraversal {

    private void helper(TreeNode root, List<Integer> postOrder) {

        if (root == null) return;

        helper(root.left, postOrder);
        helper(root.right, postOrder);

        postOrder.add(root.val);
    }

    public List<Integer> postorderTraversal(TreeNode root) {

        List<Integer> postOrder = new ArrayList<>();

        helper(root, postOrder);

        return postOrder;
    }
}
