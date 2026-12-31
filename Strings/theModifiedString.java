
 // Problem: The Modified String
 // Given a string s, insert the minimum number of characters so that
 // no three consecutive characters are identical.

 // Approach:
 // 1. Use i to mark the start of a consecutive character group.
 // 2. Use j to find the end of that group.
 // 3. Calculate the group length as j - i.
 // 4. For a group of length len, insert (len - 1) / 2 characters.
 // 5. Add the insertions and move i to j to process the next group.

 // Time Complexity: O(n)
 // Auxiliary Space: O(1)

class theModifiedString {
    public int modified(String s) {
        int count = 0;
        int i = 0;

        while (i < s.length()) {
            int j = i;

            // Find the end of the consecutive character group
            while (j < s.length() && s.charAt(j) == s.charAt(i)) {
                j++;
            }

            // Calculate the length of the group
            int len = j - i;

            // Count insertions needed for this group
            count += (len - 1) / 2;

            // Start processing the next group
            i = j;
        }

        return count;
    }
}

