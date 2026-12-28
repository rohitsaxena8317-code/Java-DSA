

class rotateString {

    /*
    ============================================================
    Approach 1: Brute Force (Rotate One Character at a Time)
    ============================================================

    Idea:
    - Rotate the string one character at a time.
    - Move the first character to the end.
    - After each rotation, compare the string with goal.
    - If they match, return true.
    - If no rotation matches, return false.

    Time Complexity: O(n^2)
    Space Complexity: O(n) if a new string is created per rotation

    Example:
    s = "abcde", goal = "cdeab"

    Rotations:
    abcde
    bcdea
    cdeab  -> Match found!

    Note:
    This is the basic idea; repeated string concatenation and
    substring creation can affect the exact implementation cost.
    */


    /*
    ============================================================
    Approach 2: Optimized Observation (String Concatenation)
    ============================================================

    Idea:
    - Both strings must have the same length.
    - Concatenate s with itself.
    - Every rotation of s appears as a substring of s + s.
    - Use indexOf(goal) to check whether goal exists.

    Example:
    s       = "abcde"
    s + s   = "abcdeabcde"
    goal    = "cdeab"

    Since goal appears in s + s, return true.

    Time Complexity: Typically O(n) for this substring search,
                     depending on the implementation.
    Space Complexity: O(n) for the concatenated string.
    */

    public boolean rotateStrings(String s, String goal) {

        // Different lengths cannot be rotations
        if (s.length() != goal.length()) {
            return false;
        }

        // Every rotation appears in the doubled string
        return (s + s).indexOf(goal) >= 0;
    }
}
