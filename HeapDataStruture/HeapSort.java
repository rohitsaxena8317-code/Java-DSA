package HeapDataStruture;

public class HeapSort {
    
        private void heapify(int arr[] , int n , int i){
        
        int largest = i;
        
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        
        if(left < n && arr[left] > arr[largest]){
            
            largest = left;
        }
        
        if(right < n && arr[right] > arr[largest]){
            
            largest = right;
        }
        
        if(largest != i){
            
            int temp = arr[largest];
            
            arr[largest] = arr[i];
            
            arr[i] = temp;
            
            heapify(arr , n , largest);
        }
    }
    public void heapSort(int arr[]) {
        // code here
        // bulid the max heap
        int n = arr.length;
        for(int i = n /2 - 1; i >= 0; i--){
            
            heapify(arr , n , i);
        }
        
        for(int i = n - 1; i  > 0; i--){
            
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            
            heapify(arr , i , 0);
        }
    }
}

                                //    <-------------Time and Space complexity---------------->
 /*
 * Problem: Heap Sort (GFG)
 * Approach: Build a Max-Heap in-place, then repeatedly swap the root (maximum)
 *           with the last element and reduce the heap size by 1.
 *
 * Time Complexity:  O(N log N) — Building max-heap takes O(N), and N-1 heapify calls take O(log N) each.
 * Auxiliary Space:  O(log N)   — Recursive call stack depth of heapify (O(1) if implemented iteratively).
 */