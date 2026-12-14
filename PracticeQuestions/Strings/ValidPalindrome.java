/**
 * https://leetcode.com/problems/valid-palindrome/description/?envType=problem-list-v2&envId=string
 */
class Solution {
    public boolean isPalindrome(String s) {

        // Start from the beginning of the string
        int leftPointer = 0;

        // Start from the end of the string
        int rightPointer = s.length() - 1;

        // Continue until both pointers meet
        while (leftPointer < rightPointer) {

            // Skip non-alphanumeric characters from the left
            if (!Character.isLetterOrDigit(s.charAt(leftPointer))) {
                leftPointer++;
                continue;
            }

            // Skip non-alphanumeric characters from the right
            if (!Character.isLetterOrDigit(s.charAt(rightPointer))) {
                rightPointer--;
                continue;
            }

            // Convert both characters to lowercase and compare
            char leftCharacter = Character.toLowerCase(s.charAt(leftPointer));
            char rightCharacter = Character.toLowerCase(s.charAt(rightPointer));

            // If characters are different, it is not a palindrome
            if (leftCharacter != rightCharacter) {
                return false;
            }

            // Move both pointers towards the center
            leftPointer++;
            rightPointer--;
        }

        // If all characters match, it is a palindrome
        return true;
    }
}
