package BinaryTree;




/*
Problem: Children Sum Property

Approach: Recursion

Algorithm:
1. If root is null, return true.
2. If root is a leaf node, return true.
3. Calculate the sum of the existing children.
   - If the left child exists, add its data.
   - If the right child exists, add its data.
4. If root.data != sum, return false.
5. Recursively check the left and right subtrees.
6. Return true only if both subtrees satisfy the property.

Key Idea:
- For every non-leaf node:
  root.data = left.data + right.data
- A missing child contributes 0.
- Leaf nodes automatically satisfy the property.

Time Complexity: O(n)
- Each node is visited at most once.

Space Complexity: O(h)
- Recursion stack, where h is the height of the tree.
- Worst case: O(n) for a skewed tree.
*/

class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}

class Solution {

    public boolean isSumProperty(Node root) {

        if (root == null) return true;

        // Leaf nodes automatically satisfy the property
        if (root.left == null && root.right == null) {
            return true;
        }

        int sum = 0;

        if (root.left != null) {
            sum += root.left.data;
        }

        if (root.right != null) {
            sum += root.right.data;
        }

        if (root.data != sum) return false;

        return isSumProperty(root.left)
                && isSumProperty(root.right);
    }
}

