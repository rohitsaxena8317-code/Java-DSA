
class StrStr {

    /*
     * APPROACH: USING indexOf()
     *
     * Idea:
     * indexOf() finds the first occurrence of needle
     * inside haystack.
     *
     * Returns:
     * - Starting index if needle is found.
     * -1 if needle is not found.
     *
     * Time Complexity: O(n * m) in the worst case
     * Space Complexity: O(1) auxiliary space
     *
     * Note: Actual performance depends on Java's
     * String.indexOf() implementation.
     */

    public int strStr(String haystack, String needle) {
        return haystack.indexOf(needle);
    }
}
