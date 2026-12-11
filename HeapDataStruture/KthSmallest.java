package HeapDataStruture;

import java.util.PriorityQueue;

public class KthSmallest {
    
    /*
     * Problem:
     * Find the Kth smallest element in an array.
     *
     * Approach: Min-Heap
     *
     * Basic Idea:
     * A Min-Heap always removes the smallest element first.
     * Remove the smallest element K times.
     * The last removed element is the Kth smallest.
     *
     * Algorithm:
     * 1. Insert all array elements into a Min-Heap.
     * 2. Remove the smallest element K times.
     * 3. Return the last removed element.
     *
     * Example:
     * Input: arr = [7, 10, 4, 3, 20, 15], k = 3
     *
     * Sorted order: [3, 4, 7, 10, 15, 20]
     * 1st smallest = 3
     * 2nd smallest = 4
     * 3rd smallest = 7
     *
     * Output: 7
     *
     * Time Complexity: O(n log n)
     * Space Complexity: O(n) for the Min-Heap
     *
     * Note:
     * Duplicate elements are counted separately.
     * For example, [2, 2, 5], k = 2 gives 2.
     */

    public int kthSmallest(int[] arr, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Insert all elements into the Min-Heap.
        for (int elem : arr) {
            pq.add(elem);
        }

        int ans = 0;

        // Remove the smallest element K times.
        for (int i = 0; i < k; i++) {
            ans = pq.poll();
        }

        return ans;
    }
}
