
 // Problem: Sum all numbers present in an alphanumeric string.
 // Example: s = "1abc23" -> Output: 24
 // Approach: Build each number digit by digit. When a non-digit appears,
 // add the completed number to sum and reset curr to 0.
 // Add curr once more after the loop in case the string ends with a digit.
 // Time Complexity: O(n)
 // Space Complexity: O(1)

class sumNumbersInString {
    public static int findSum(String s) {
        int sum = 0;
        int curr = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                curr = curr * 10 + (ch - '0');
            } else {
                sum += curr;
                curr = 0;
            }
        }

        // Handle a number ending at the last character
        sum += curr;

        return sum;
    }
}
