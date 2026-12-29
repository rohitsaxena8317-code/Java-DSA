

class BinarySubstring {

    /*
     * APPROACH 1: BRUTE FORCE
     *
     * Idea:
     * Check every possible substring.
     * If the starting character is '1',
     * count every ending position containing '1'.
     *
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     */

    /*
    public long binarySubstring(String s) {
        long count = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {

            // A valid substring must start with '1'
            if (s.charAt(i) != '1') {
                continue;
            }

            for (int j = i; j < n; j++) {

                // Valid substring must end with '1'
                if (s.charAt(j) == '1') {
                    count++;
                }
            }
        }

        return count;
    }
    */


    /*
     * APPROACH 2: OPTIMIZED
     *
     * Idea:
     * Count the total number of '1' characters.
     *
     * If there are k ones, the number of substrings
     * including single-character "1" substrings is:
     *
     * 1 + 2 + 3 + ... + k
     * = k * (k + 1) / 2
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */

    public long binarySubstring(String s) {
        long ones = 0;

        // Count the number of ones
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                ones++;
            }
        }

        return ones * (ones + 1) / 2;

        // If the problem excludes single-character substrings,
        // use: return ones * (ones - 1) / 2;
    }
}
