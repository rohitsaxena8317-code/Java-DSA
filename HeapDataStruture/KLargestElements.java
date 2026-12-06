
package HeapDataStruture;

import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

/*
 * Problem: K Largest Elements (GFG)
 * Link: https://www.geeksforgeeks.org/problems/k-largest-elements4206/1
 *
 * Description:
 * Given an array arr[] of positive integers and an integer k, return the k
 * largest elements in decreasing order.
 *
 * ============================================================================
 * Approach 1 (Active - Optimal): Min-Heap of Size K
 * Intuition: Maintain a Min-Heap storing only the k largest elements seen so
 *            far. Whenever a larger element arrives, evict the smallest root.
 *            Finally, poll all k elements and reverse to get decreasing order.
 *
 * Time Complexity:  O(N log K) — N insertions/deletions in a heap of size K
 *                   + O(K log K) to extract and reverse
 * Auxiliary Space:  O(K)       — Heap stores at most K elements at any time
 * ============================================================================
 */
public class KLargestElements {

    public ArrayList<Integer> kLargest(int[] arr, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int n = arr.length;

        for (int i = 0; i < k; i++) {
            pq.add(arr[i]);
        }

        for (int i = k; i < n; i++) {
            if (pq.peek() < arr[i]) {
                pq.poll();
                pq.add(arr[i]);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();
        while (!pq.isEmpty()) {
            ans.add(pq.poll());
        }

        Collections.reverse(ans);
        return ans;
    }

    /*
     * ============================================================================
     * Approach 2 (Alternative): Max-Heap of Size N
     * Intuition: Insert all N elements into a Max-Heap, then poll the top K
     *            maximum elements directly in decreasing order.
     *
     * Time Complexity:  O(N log N + K log N) — Inserting N elements + polling K times
     * Auxiliary Space:  O(N)                 — Heap stores all N elements
     * ============================================================================
     *
     * public ArrayList<Integer> kLargestMaxHeap(int[] arr, int k) {
     *     PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
     *     ArrayList<Integer> ans = new ArrayList<>();
     *
     *     for (int elem : arr) {
     *         pq.add(elem);
     *     }
     *
     *     while (!pq.isEmpty() && k > 0) {
     *         ans.add(pq.poll());
     *         k--;
     *     }
     *
     *     return ans;
     * }
     */

    /*
     * ============================================================================
     * Approach 3 (Alternative): Sorting
     * Intuition: Sort the entire array in ascending order and collect the last K
     *            elements from right to left.
     *
     * Time Complexity:  O(N log N) — Due to Arrays.sort(arr)
     * Auxiliary Space:  O(1)       — In-place sort (excluding output ArrayList)
     * ============================================================================
     *
     * public ArrayList<Integer> kLargestSorting(int[] arr, int k) {
     *     Arrays.sort(arr);
     *     ArrayList<Integer> ans = new ArrayList<>();
     *     for (int i = arr.length - 1; i >= arr.length - k; i--) {
     *         ans.add(arr[i]);
     *     }
     *     return ans;
     * }
     */
}