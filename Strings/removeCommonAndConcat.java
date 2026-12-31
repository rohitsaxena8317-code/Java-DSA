
 // Problem: Given two strings s1 and s2, remove all characters that occur in both strings.
 // Concatenate the remaining characters in their original order.
 // Return "-1" if no characters remain.
 
 // Approach:
 // 1. Use a boolean array to mark characters present in s2.
 // 2. Use another boolean array to mark characters present in s1.
 // 3. Add characters from s1 that are absent from s2.
 // 4. Add characters from s2 that are absent from s1.
 // 5. Return "-1" if the result is empty.
 
 class removeCommonAndConcat {
     public static String concatenatedString(String s1, String s2) {
         // Mark characters present in s2
         boolean[] inS2 = new boolean[26];
 
         for (int i = 0; i < s2.length(); i++) {
             inS2[s2.charAt(i) - 'a'] = true;
         }
 
         // Mark characters present in s1
         boolean[] inS1 = new boolean[26];
 
         for (int i = 0; i < s1.length(); i++) {
             inS1[s1.charAt(i) - 'a'] = true;
         }
 
         StringBuilder ans = new StringBuilder();
 
         // Keep characters from s1 that are not present in s2
         for (int i = 0; i < s1.length(); i++) {
             char ch = s1.charAt(i);
 
             if (!inS2[ch - 'a']) {
                 ans.append(ch);
             }
         }
 
         // Keep characters from s2 that are not present in s1
         for (int i = 0; i < s2.length(); i++) {
             char ch = s2.charAt(i);
 
             if (!inS1[ch - 'a']) {
                 ans.append(ch);
             }
         }
 
         // Return -1 if no characters remain
         return ans.length() == 0 ? "-1" : ans.toString();
     }
 }
 
 // Time Complexity: O(n + m)
 // Auxiliary Space: O(1), because both boolean arrays have fixed size 26.
 // Output Space: O(n + m) in the worst case.
