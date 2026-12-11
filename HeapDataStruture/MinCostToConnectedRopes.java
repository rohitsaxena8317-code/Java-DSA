package HeapDataStruture;

import java.util.PriorityQueue;

public class MinCostToConnectedRopes {
    
      /*
     * Problem:
     * Connect all ropes into one rope with minimum total cost.
     * The cost of connecting two ropes is the sum of their lengths.
     *
     * Approach: Greedy + Min-Heap
     *
     * Basic Idea:
     * Always connect the two smallest ropes first.
     * Use a Min-Heap to efficiently retrieve the two smallest ropes.
     *
     * Algorithm:
     * 1. Insert all rope lengths into a Min-Heap.
     * 2. Initialize totalCost = 0.
     * 3. While more than one rope remains:
     *    a. Extract the two smallest ropes.
     *    b. Calculate their combined length.
     *    c. Add the combined length to totalCost.
     *    d. Insert the combined rope back into the heap.
     * 4. Return totalCost.
     *
     * Example:
     * Input: arr = [4, 3, 2, 6]
     *
     * Connect 2 + 3 = 5, totalCost = 5
     * Heap: [4, 5, 6]
     *
     * Connect 4 + 5 = 9, totalCost = 14
     * Heap: [6, 9]
     *
     * Connect 6 + 9 = 15, totalCost = 29
     * Heap: [15]
     *
     * Output: 29
     *
     * Time Complexity: O(n log n)
     * Space Complexity: O(n) for the Min-Heap
     */

    public int minCost(int[] arr) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Insert all rope lengths into the Min-Heap.
        for (int ropeLength : arr) {
            pq.add(ropeLength);
        }

        int totalCost = 0;

        // Connect the two smallest ropes until one rope remains.
        while (pq.size() > 1) {

            int firstRope = pq.poll();
            int secondRope = pq.poll();

            int cost = firstRope + secondRope;

            // Add the current connection cost.
            totalCost += cost;

            // Insert the newly formed rope back into the heap.
            pq.add(cost);
        }

        return totalCost;
    }
}
