/**
 * https://leetcode.com/problems/longest-common-prefix/?envType=problem-list-v2&envId=string
 */
class Solution {
    public String longestCommonPrefix(String[] strs) {

        // Take the first string as a reference
        for (int i = 0; i < strs[0].length(); i++) {

            // Get the current character from the first string
            char ch = strs[0].charAt(i);

            // Compare this character with all other strings
            for (int j = 1; j < strs.length; j++) {

                // Check if the current string is too short
                // or if the characters are different
                if (i >= strs[j].length() || strs[j].charAt(i) != ch) {

                    // Return the common prefix found so far
                    return strs[0].substring(0, i);
                }
            }
        }

        // If all characters match, return the first string
        return strs[0];
    }
}
