
class Solution {

    public int numberOfSubarrays(int[] nums, int k) {

        // We need subarrays having exactly k odd numbers.

        // Formula:
        // Exactly k = At most k - At most (k-1)

        int first = atMost(nums, k);
        int second = atMost(nums, k - 1);

        return first - second;
    }

    public int atMost(int[] nums, int k) {

        int n = nums.length;

        int low = 0;       // Starting point of sliding window
        int oddcount = 0;  // Counts odd numbers in current window
        int valid = 0;     // Stores total valid subarrays

        // high expands the window towards the right
        for(int high = 0; high < n; high++) {

            // Step 1: Check whether the new element is odd
            if(nums[high] % 2 != 0) {
                oddcount++;
            }

            // Step 2: If oddcount becomes greater than k,
            // shrink the window from the left.
            while(oddcount > k) {

                // If the element being removed is odd,
                // decrease the odd count.
                if(nums[low] % 2 != 0) {
                    oddcount--;
                }

                // Move the starting point forward
                low++;
            }

            // Step 3: Count all valid subarrays
            // ending at the current high index.
            //
            // Number of subarrays =
            // high - low + 1

            valid = valid + (high - low + 1);
        }

        // Return the total subarrays having at most k odd numbers
        return valid;
    }
}
