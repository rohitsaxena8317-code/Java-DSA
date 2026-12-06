package HeapDataStruture;

import java.util.Arrays;
// import java.util.PriorityQueue;

//  <--------------------Problem Statement--------------------------------->
/*Problem: Maximize Toys / Maximum Count with Sum Limited to K (GFG)
 * Link: https://www.geeksforgeeks.org/problems/maximize-toys0331/1
 *
 * Description:
 * Given an array arr[] of length N representing toy prices and an integer K
 * representing your budget, find the maximum number of toys you can buy.
 *
 * ============================================================================
 * Approach 1 (Active): Greedy + Sorting
 * Intuition: To maximize the count of toys within budget K, always buy the
 *            cheapest available toys first.
 *
 * Time Complexity:  O(N log N) — Due to Arrays.sort(arr)
 * Auxiliary Space:  O(1)       — In-place sorting (O(log N) internal stack space)
*/

public class BuyMaximumWithGivenSum {
    
    public int toyCount(int[] arr, int k) {
        Arrays.sort(arr);

        int count = 0;
        int i = 0;
        int n = arr.length;

        while (i < n && k - arr[i] >= 0) {
            k -= arr[i];
            count++;
            i++;
        }

        return count;
    }
    
 
   
    
}

/*
     * ============================================================================
     * Approach 2 (Alternative): Min-Heap (PriorityQueue)
     * Intuition: Insert all toy prices into a Min-Heap so the cheapest toy is
     *            always at the root. Repeatedly poll the minimum price while
     *            budget K allows.
     *
     * Time Complexity:  O(N log N) — O(N log N) to insert N elements + O(C log N) to poll C toys
     *                   (Note: Can be O(N + C log N) if heapified in-place)
     * Auxiliary Space:  O(N)       — Extra space for storing N elements in the PriorityQueue
     * ============================================================================
     *
     * public int toyCountMinHeap(int[] arr, int k) {
     *     PriorityQueue<Integer> minHeap = new PriorityQueue<>();
     *     for (int price : arr) {
     *         minHeap.add(price);
     *     }
     *
     *     int count = 0;
     *     while (!minHeap.isEmpty() && k >= minHeap.peek()) {
     *         k -= minHeap.poll();
     *         count++;
     *     }
     *
     *     return count;
     * }
     */

