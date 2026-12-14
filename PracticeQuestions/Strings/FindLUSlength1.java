/**
 * https://leetcode.com/problems/longest-uncommon-subsequence-i/description/?envType=problem-list-v2&envId=string
 */

class Solution {
    public int findLUSlength(String a, String b) {

        // If both strings are identical, no uncommon subsequence exists
        if (a.equals(b)) {
            return -1;
        }

        // Return the length of the longer string
        return Math.max(a.length(), b.length());
    }
}

