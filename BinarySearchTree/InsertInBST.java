
package BinarySearchTree;

 /*
  * BST Insertion - Recursive Approach
  *
  * Algorithm:
  * 1. If root is null, create and return a new node.
  * 2. If key < root.data, recursively insert into the left subtree.
  * 3. If key > root.data, recursively insert into the right subtree.
  * 4. Return root to maintain the BST.
  *
  * Time Complexity: O(h), worst case O(n)
  * Auxiliary Space: O(h) due to recursion
  */

class InsertBST {
    public Node insert(Node root, int key) {

        if (root == null) return new Node(key);

        if (key < root.data) {
            root.left = insert(root.left, key);
        } else if (key > root.data) {
            root.right = insert(root.right, key);
        }

        return root;
    }
}
