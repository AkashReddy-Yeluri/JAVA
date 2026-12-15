/**
 * https://leetcode.com/problems/remove-element/description/?envType=problem-list-v2&envId=array
 */

class Solution {

    public int removeElement(int[] nums, int val) {

        // Position where the next valid element should be placed
        int nextPosition = 0;

        // Visit every element in the original array
        for (int currentIndex = 0; currentIndex < nums.length; currentIndex++) {

            // Check whether the current element is not equal to val
            if (nums[currentIndex] != val) {

                // Place the valid element at the next available position
                nums[nextPosition] = nums[currentIndex];

                // Move to the next available position
                nextPosition++;
            }
        }

        // Return the number of elements that are not equal to val
        return nextPosition;
    }
}