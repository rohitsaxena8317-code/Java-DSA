package HeapDataStruture;

import java.util.PriorityQueue;

public class sortKSortedArray {

// Given an array arr[], where each element is at most k positions away from its correct position in the sorted order. Your task is to restore the sorted order of arr[] by rearranging the elements in place.

// Examples:

// Input: arr[] = [2, 3, 1, 4], k = 2
// Output: [1, 2, 3, 4]
// Explanation: All elements are at most k = 2 positions away from their correct positions.
// Element 1 moves from index 2 to 0
// Element 2 moves from index 0 to 1
// Element 3 moves from index 1 to 2
// Element 4 stays at index 3

                                //   <----------Java code------------------->
public void nearlySorted(int[] arr, int k) {
        // code here
        int n = arr.length;

       
        PriorityQueue<Integer>pq = new PriorityQueue<>();
        
        for(int i = 0; i <= k; i++){
            
            pq.add(arr[i]);
        }
        
        int idx = 0;
        
        for(int i = k + 1; i < n; i++){
            
            arr[idx++] = pq.poll();
            
            pq.add(arr[i]);
        }
        
        while(pq.isEmpty() == false){
            
            arr[idx++] = pq.poll();
        }
    }                            
    
}
