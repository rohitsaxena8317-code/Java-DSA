package BinarySearchTree;

/*
 * BST Deletion - Recursive Approach
 *
 * Algorithm:
 * 1. Search for the node using BST properties.
 * 2. If root is null, return null.
 * 3. If the node has no left child, return its right child.
 * 4. If the node has no right child, return its left child.
 * 5. If both children exist:
 *    - Find inorder successor (smallest node in right subtree).
 *    - Copy successor's value to the current node.
 *    - Recursively delete the original successor.
 * 6. Return root.
 *
 * Time Complexity: O(h), worst case O(n)
 * Auxiliary Space: O(h) due to recursion
 */

 class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
         this.left = left;
          this.right = right;
      }
  }
class DeletionInBST {

    TreeNode getSucc(TreeNode root) {
        TreeNode curr = root.right;

        while (curr != null && curr.left != null) {
            curr = curr.left;
        }

        return curr;
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;

        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        } else {
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            } else {
                TreeNode succ = getSucc(root);

                root.val = succ.val;

                root.right = deleteNode(root.right, succ.val);
            }
        }

        return root;
    }
}
