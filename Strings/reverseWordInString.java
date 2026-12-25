package Strings;




class reverseWords {

    /*
     * PROBLEM: Reverse Words in a String
     *
     * Reverse the order of words in a string.
     * Remove leading, trailing and extra spaces.
     *
     * Example 1:
     * Input:  "the sky is blue"
     * Output: "blue is sky the"
     *
     * Example 2:
     * Input:  "  hello   world  "
     * Output: "world hello"
     *
     * Example 3:
     * Input:  "Java"
     * Output: "Java"
     */


    /*
     * APPROACH 1: BUILT-IN METHODS
     *
     * IDEA:
     * Use trim(), split() and StringBuilder.
     *
     * STEPS:
     * 1. Remove leading and trailing spaces using trim().
     * 2. Split words using split("\\s+").
     * 3. Traverse the words array from right to left.
     * 4. Append each word with one space between words.
     *
     * CODE:
     *
     * String[] words = s.trim().split("\\s+");
     * StringBuilder ans = new StringBuilder();
     *
     * for (int k = words.length - 1; k >= 0; k--) {
     *     ans.append(words[k]);
     *
     *     if (k > 0) {
     *         ans.append(" ");
     *     }
     * }
     *
     * return ans.toString();
     *
     * TIME: O(n)
     * SPACE: O(n)
     *
     * NOTE:
     * Short and convenient when built-in methods are allowed.
     */


    /*
     * APPROACH 2: STACK
     *
     * IDEA:
     * Push each complete word onto a Stack.
     * Since Stack follows LIFO (Last In, First Out),
     * popping words gives them in reverse order.
     *
     * STEPS:
     * 1. Traverse the string character by character.
     * 2. Build the current word using StringBuilder.
     * 3. When a space is found, push the word if it is
     *    non-empty, then clear the current word.
     * 4. After the loop, push the last word if non-empty.
     * 5. Pop the words and join them using one space.
     *
     * CODE:
     *
     * Stack<String> stack = new Stack<>();
     * StringBuilder word = new StringBuilder();
     *
     * for (int k = 0; k < s.length(); k++) {
     *     char ch = s.charAt(k);
     *
     *     if (ch == ' ') {
     *         if (word.length() > 0) {
     *             stack.push(word.toString());
     *             word.setLength(0);
     *         }
     *     } else {
     *         word.append(ch);
     *     }
     * }
     *
     * // Push the final word, if present
     * if (word.length() > 0) {
     *     stack.push(word.toString());
     * }
     *
     * StringBuilder ans = new StringBuilder();
     *
     * while (!stack.isEmpty()) {
     *     if (ans.length() > 0) {
     *         ans.append(" ");
     *     }
     *
     *     ans.append(stack.pop());
     * }
     *
     * return ans.toString();
     *
     * TIME: O(n)
     * SPACE: O(n)
     *
     * IMPORTANT:
     * Check word.length() > 0, not > 1.
     * Otherwise, one-character words would be skipped.
     * Do not push empty words caused by extra spaces.
     */


    /*
     * APPROACH 3: TWO POINTERS + REVERSAL
     *
     * IDEA:
     * Remove extra spaces, reverse every word, then reverse
     * the entire cleaned string.
     *
     * EXAMPLE:
     * Original:          "hello world"
     * Reverse each word: "olleh dlrow"
     * Reverse all:       "world hello"
     *
     * STEP 1: REMOVE EXTRA SPACES
     *
     * Convert the string into a character array.
     *
     * j = reading pointer.
     * i = writing pointer.
     *
     * Skip spaces. Before each word after the first,
     * write exactly one space. Copy each word into the
     * beginning of the same array.
     *
     * The first i characters now contain the cleaned string.
     *
     * STEP 2: REVERSE EACH WORD
     *
     * Use start to mark the word's beginning.
     * When end reaches a space, reverse from start to end - 1.
     * Then set start = end + 1.
     *
     * Reverse the last word separately because it has
     * no trailing space.
     *
     * STEP 3: REVERSE THE ENTIRE CLEANED STRING
     *
     * Reverse indexes 0 to i - 1.
     * The words are now in reverse order.
     *
     * TIME: O(n)
     * SPACE: O(n) in Java because toCharArray() allocates
     * a new array. Reversal itself uses O(1) extra space.
     *
     * NOTE:
     * This is the manual approach to practise for interviews.
     */


    public String reverseWord(String s) {

        char[] arr = s.toCharArray();
        int n = arr.length;

        int i = 0;
        int j = 0;

        // STEP 1: Remove extra spaces
        while (j < n) {

            if (arr[j] == ' ') {
                j++;
                continue;
            }

            // Add one space before each word except the first
            if (i > 0) {
                arr[i++] = ' ';
            }

            // Copy the complete word
            while (j < n && arr[j] != ' ') {
                arr[i++] = arr[j++];
            }
        }

        // STEP 2: Reverse each word individually
        int start = 0;

        for (int end = 0; end < i; end++) {

            if (arr[end] == ' ') {
                reverse(arr, start, end - 1);
                start = end + 1;
            }
        }

        // Reverse the last word
        reverse(arr, start, i - 1);

        // STEP 3: Reverse the entire cleaned string
        reverse(arr, 0, i - 1);

        return new String(arr, 0, i);
    }


    /*
     * HELPER METHOD: REVERSE A RANGE
     *
     * Swap characters from both ends and move inward.
     *
     * TIME: O(length of the range)
     * SPACE: O(1)
     */
    private void reverse(char[] arr, int st, int end) {

        while (st < end) {
            char temp = arr[st];
            arr[st] = arr[end];
            arr[end] = temp;

            st++;
            end--;
        }
    }
}
