package HeapDataStruture;

import java.util.HashMap;
import java.util.PriorityQueue;

public class RearrangeToMakeAdjacentDifferent {
    
       static class Pair {
        char elem;
        int freq;

        Pair(char elem, int freq) {
            this.elem = elem;
            this.freq = freq;
        }
    }

    public boolean canRearrange(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Count the frequency of each character
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Max-Heap: character with highest frequency comes first
        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.freq, a.freq)
        );

        for (char ch : map.keySet()) {
            pq.add(new Pair(ch, map.get(ch)));
        }

        Pair prev = null;

        while (!pq.isEmpty()) {

            Pair curr = pq.poll();

            // Use one occurrence of the current character
            curr.freq--;

            // Reinsert the previous character if occurrences remain
            if (prev != null && prev.freq > 0) {
                pq.add(prev);
            }

            // Keep the current character out of the heap for now
            prev = curr;
        }

        // If occurrences remain, they could not be placed
        return prev == null || prev.freq == 0;
    }
}
