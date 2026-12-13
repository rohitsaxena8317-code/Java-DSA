package BinarySearchTree;
   
   /*

     * APPROACH 1: Find Maximum in Left & Minimum in Right
     *
     * Idea:
     * 1. Find maximum value in the left subtree.
     * 2. Find minimum value in the right subtree.
     * 3. If leftMax >= root.val OR rightMin <= root.val,
     *    the tree is not a BST.
     * 4. Recursively validate left and right subtrees.
     *
     * Time Complexity: O(n^2) worst case
     * Space Complexity: O(h) recursion stack
     */

    /*
    private long maximum(TreeNode root) {
        if (root == null) return Long.MIN_VALUE;

        return Math.max(root.val,
                Math.max(maximum(root.left), maximum(root.right)));
    }

    private long minimum(TreeNode root) {
        if (root == null) return Long.MAX_VALUE;

        return Math.min(root.val,
                Math.min(minimum(root.left), minimum(root.right)));
    }

    public boolean isValidBST(TreeNode root) {
        if (root == null) return true;

        long leftMax = maximum(root.left);
        long rightMin = minimum(root.right);

        if (leftMax >= root.val || rightMin <= root.val) {
            return false;
        }

        return isValidBST(root.left) && isValidBST(root.right);
    }
    */


    /*
     * APPROACH 2: Range / -Infinity to +Infinity
     *
     * Idea:
     * Every node must lie within the range defined by its ancestors.
     *
     * Left subtree: values must be smaller than root.val.
     * Right subtree: values must be greater than root.val.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(h) recursion stack
     */

    /*
    private boolean helper(TreeNode root, long min, long max) {
        if (root == null) return true;

        if (root.val <= min || root.val >= max) {
            return false;
        }

        return helper(root.left, min, root.val)
            && helper(root.right, root.val, max);
    }

    public boolean isValidBST(TreeNode root) {
        return helper(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    */


    /*
     * APPROACH 3: Inorder Traversal + Previous Node (prev)
     *
     * Idea:
     * Inorder traversal of a valid BST produces a strictly
     * increasing sequence.
     *
     * 1. Traverse Left -> Root -> Right.
     * 2. Compare current node with the previous node.
     * 3. If root.val <= prev.val, return false.
     * 4. Otherwise, update prev to the current node.
     *
     * TreeNode[] allows us to share the previous-node reference
     * across recursive calls.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(h) recursion stack
     */
      public class checkForBST{

      
       private boolean inorder(TreeNode root, TreeNode[] prev) {
        if (root == null) return true;

        // Step 1: Visit the left subtree
        if (!inorder(root.left, prev)) return false;

        // Step 2: Current value must be greater than previous
        if (prev[0] != null && root.val <= prev[0].val) {
            return false;
        }

        // Update previous node
        prev[0] = root;

        // Step 3: Visit the right subtree
        return inorder(root.right, prev);
    }

    public boolean isValidBST(TreeNode root) {
        return inorder(root, new TreeNode[1]);
    }
}