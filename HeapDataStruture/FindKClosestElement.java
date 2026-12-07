package HeapDataStruture;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

//    <-------------Time and Space complexity---------------->
/*
 * Problem: 658. Find K Closest Elements (LeetCode)
 * Approach: Maintain a Max-Heap of size k storing (num, diff) pairs where diff = |num - x|.
 *           Evict the pair with the largest diff first; if diffs are equal, evict the larger num.
 *           Sort the remaining k elements in ascending order before returning.
 *
 * Time Complexity:  O(N log K + K log K) — Each of the N elements takes O(log K) for heap push/pop,
 *                                          plus O(K log K) to sort the final K elements.
 * Auxiliary Space:  O(K)                 — PriorityQueue and result list store at most K elements.
 */

public class FindKClosestElement {
    
      class Pair{
        int num;
        int diff;

        Pair(int num , int diff){

            this.num = num;
            this.diff = diff;
        }
    }
    public List<Integer> findClosestElements(int[] arr, int k, int x) {

        PriorityQueue<Pair>pq = new PriorityQueue<>((a , b) -> {
        
        if(a.diff != b.diff){

            return Integer.compare(b.diff , a.diff);
        }else{

            return Integer.compare(b.num , a.num);
        }
        
     } );

        for(int i = 0; i < arr.length; i++){

            int diff = Math.abs(arr[i] - x);

            pq.offer(new Pair(arr[i] , diff));

            if(pq.size() > k){

                pq.poll();
            }
        }

        ArrayList<Integer>ans = new ArrayList<>();

        while(pq.isEmpty() == false){

            ans.add(pq.poll().num);
        }

        Collections.sort(ans);

        return ans;
        
    }
}
