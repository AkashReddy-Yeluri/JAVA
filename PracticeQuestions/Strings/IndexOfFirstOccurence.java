/**
 * https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/description/?envType=problem-list-v2&envId=string
 */
class Solution {
    public int strStr(String haystack, String needle) {

        // Check every possible starting position in haystack
        for (int startingIndex = 0; startingIndex <= haystack.length() - needle.length(); startingIndex++) {

            // Assume that the needle matches at this position
            boolean isMatch = true;

            // Compare each character of needle with haystack
            for (int characterIndex = 0; characterIndex < needle.length(); characterIndex++) {

                if (haystack.charAt(startingIndex + characterIndex) != needle.charAt(characterIndex)) {

                    // Characters do not match
                    isMatch = false;
                    break;
                }
            }

            // If all characters match, return the starting index
            if (isMatch) {
                return startingIndex;
            }
        }

        // Needle was not found anywhere
        return -1;
    }
}
