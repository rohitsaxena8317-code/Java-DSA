package BinarySearchTree;

import java.util.ArrayList;


/*
 * Problem: Two Sum in a BST
 *
 * Given a BST and a target, check whether two different nodes
 * have values whose sum equals the target.
 *
 * --------------------------------------------------
 * APPROACH 1: Inorder Traversal + HashSet
 *
 * Idea:
 * For each node, check whether (target - root.val)
 * already exists in the HashSet.
 *
 * Steps:
 * 1. Traverse using inorder.
 * 2. Check if the complement exists in the set.
 * 3. If found, return true.
 * 4. Otherwise, add the current value to the set.
 *
 * Time Complexity: O(n) average
 * Space Complexity: O(n)
 */

/*
class Solution {

    private boolean helper(HashSet<Integer> set, TreeNode root, int k) {
        if (root == null) return false;

        if (helper(set, root.left, k)) return true;

        if (set.contains(k - root.val)) {
            return true;
        }

        set.add(root.val);

        return helper(set, root.right, k);
    }

    public boolean findTarget(TreeNode root, int k) {
        HashSet<Integer> set = new HashSet<>();
        return helper(set, root, k);
    }
}
*/


/*
 * --------------------------------------------------
 * APPROACH 2: Inorder Traversal + Two Pointers
 *
 * Idea:
 * Inorder traversal of a BST gives sorted values.
 * Use two pointers to find the target sum.
 *
 * Steps:
 * 1. Store inorder values in an ArrayList.
 * 2. Initialize start = 0 and end = list.size() - 1.
 * 3. If sum == target, return true.
 * 4. If sum < target, increment start.
 * 5. If sum > target, decrement end.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class PairSumWithGivenBST {

    private void inOrder(TreeNode root, ArrayList<Integer> list) {
        if (root == null) return;

        inOrder(root.left, list);
        list.add(root.val);
        inOrder(root.right, list);
    }

    public boolean findTarget(TreeNode root, int k) {
        ArrayList<Integer> list = new ArrayList<>();

        inOrder(root, list);

        int start = 0;
        int end = list.size() - 1;

        while (start < end) {
            int sum = list.get(start) + list.get(end);

            if (sum == k) {
                return true;
            } else if (sum < k) {
                start++;
            } else {
                end--;
            }
        }

        return false;
    }
}
