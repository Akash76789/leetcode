
class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {

        // If k is 1 or less, no positive product can be smaller than k
        if(k <= 1) {
            return 0;
        }

        int n = nums.length;
        int product = 1;
        int low = 0;
        int number = 0;

        for(int high = 0; high < n; high++) {

            // Multiply the current element into the window product
            product = product * nums[high];

            // Shrink the window if product becomes greater than or equal to k
            while(product >= k) {

                // Remove the leftmost element from the product
                product = product / nums[low];

                // Move the left pointer forward
                low++;
            }

            // Count all valid subarrays ending at high
            number += high - low + 1;
        }

        // Return the total number of valid subarrays
        return number;
    }
}
