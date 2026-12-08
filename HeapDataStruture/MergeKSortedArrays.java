package HeapDataStruture;

import java.util.ArrayList;
import java.util.PriorityQueue;

// Basic Idea:
// Each row of mat is already sorted. Maintain a Min-Heap of size at most n
// holding Pair(val, row, col) for the current smallest unvisited element in each row.
// Repeatedly pop the smallest value, append it to ans, and push the next element
// from that same row if currCol + 1 < mat[currRow].length.
//
// Time Complexity: O(n * m * log(n))
//   - Total elements = n * m; each heap push/pop costs O(log n).
// Space Complexity: O(n) auxiliary heap space + O(n * m) output list space.

public class MergeKSortedArrays {

    static class Pair {
        int val;
        int row;
        int col;

        Pair(int val, int row, int col) {
            this.val = val;
            this.row = row;
            this.col = col;
        }
    }

    public ArrayList<Integer> mergeArrays(int[][] mat) {
        // Code here
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> 
            a.val - b.val
        );

        // put the first element of each array
        for (int i = 0; i < mat.length; i++) {
            if (mat[i].length > 0) {
                pq.offer(new Pair(mat[i][0], i, 0));
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        while (pq.isEmpty() == false) {
            Pair curr = pq.poll();

            int currRow = curr.row;
            int currCol = curr.col;
            ans.add(curr.val);

            if (currCol + 1 < mat[currRow].length) {
                pq.offer(new Pair(mat[currRow][currCol + 1], currRow, currCol + 1));
            }
        }

        return ans;
    }
    
}
