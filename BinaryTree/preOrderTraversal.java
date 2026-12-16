package BinaryTree;

/*
Approach: Recursive

Algorithm:
1. If root is null, return.
2. Add the current node's value to the result list.
3. Recursively traverse the left subtree.
4. Recursively traverse the right subtree.

Preorder Traversal: Root -> Left -> Right

Time Complexity: O(n)
- Each node is visited exactly once.

Space Complexity: O(n)
- O(n) for storing the result.
- O(h) for the recursion stack, where h is the height of the tree.
*/
import java.util.*;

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

class PreOrderTraversal {

    private void helper(TreeNode root, List<Integer> preOrder) {

        if (root == null) return;

        preOrder.add(root.val);

        helper(root.left, preOrder);
        helper(root.right, preOrder);
    }

    public List<Integer> preorderTraversal(TreeNode root) {

        List<Integer> preOrder = new ArrayList<>();

        helper(root, preOrder);

        return preOrder;
    }

  
}
