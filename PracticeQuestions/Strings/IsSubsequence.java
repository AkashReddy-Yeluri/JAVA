/**
 * https://leetcode.com/problems/is-subsequence/description/?envType=problem-list-v2&envId=string
 */

class Solution {
    public boolean isSubsequence(String s, String t) {

        // Pointer for the string we want to find
        int subsequenceIndex = 0;

        // Pointer for the original string
        int originalStringIndex = 0;

        // Continue until we finish checking either string
        while (subsequenceIndex < s.length() &&
                originalStringIndex < t.length()) {

            // Check whether the current characters match
            if (s.charAt(subsequenceIndex) ==
                    t.charAt(originalStringIndex)) {

                // Move to the next character of s
                subsequenceIndex++;
            }

            // Always move forward in t
            originalStringIndex++;
        }

        // If all characters of s were found, return true
        return subsequenceIndex == s.length();
    }
}

