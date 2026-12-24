package Strings;
class palindromeNumber {

    public boolean isPalindrome(int x) {

        /*
         * BASIC APPROACH: Reverse the entire number
         *
         * 1. Store the original number.
         * 2. Reverse all digits using % 10 and / 10.
         * 3. Compare the reversed number with the original.
         *
         * Time Complexity: O(log10(n))
         * Space Complexity: O(1)
         *
         * Drawback:
         * - Negative numbers need special handling.
         * - Reversing a large number can cause integer overflow.
         *
         * Example:
         * x = 121
         * revNum = 121
         * Original number = 121
         * Therefore, it is a palindrome.
         */

        /*
         * OPTIMAL APPROACH: Reverse only half the number
         *
         * Key Idea:
         * A palindrome reads the same forward and backward.
         * We only need to reverse half the digits and compare
         * the two halves.
         *
         * Example: x = 1221
         *
         * Step 1: x = 122,  revNum = 1
         * Step 2: x = 12,   revNum = 12
         *
         * Now x == revNum, so it is a palindrome.
         *
         * For odd-digit numbers, the middle digit is ignored
         * using revNum / 10.
         *
         * Time Complexity: O(log10(n))
         * Space Complexity: O(1)
         */

        // Negative numbers cannot be palindromes.
        // Numbers ending in zero cannot be palindromes,
        // except zero itself.
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int revNum = 0;

        // Reverse only half of the digits.
        while (x > revNum) {
            revNum = revNum * 10 + x % 10;
            x = x / 10;
        }

        // Even digits: x == revNum
        // Odd digits: ignore the middle digit using revNum / 10.
        return x == revNum || x == revNum / 10;
    }
}
