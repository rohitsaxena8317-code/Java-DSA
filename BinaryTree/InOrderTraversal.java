package BinaryTree;
import java.util.*;
/*
Problem: Binary Tree Inorder Traversal

Approach: Recursive

Algorithm:
1. If root is null, return.
2. Traverse the left subtree.
3. Store the current node's value.
4. Traverse the right subtree.

Inorder Traversal: Left -> Root -> Right

Time Complexity: O(n)
Space Complexity: O(n) for the result list
                 O(h) for the recursion stack,
                 where h is the height of the tree.
*/

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }
}

class inorderTraversal {

    private void helper(TreeNode root, ArrayList<Integer> inOrder) {

        if (root == null) return;

        helper(root.left, inOrder);

        inOrder.add(root.val);

        helper(root.right, inOrder);
    }

    public List<Integer> inOrderTraversal(TreeNode root) {

        ArrayList<Integer> inOrder = new ArrayList<>();

        helper(root, inOrder);

        return inOrder;
    }
}
