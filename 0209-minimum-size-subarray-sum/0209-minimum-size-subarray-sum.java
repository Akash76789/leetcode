
class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int sum = 0;
        int n = nums.length;
        int low = 0;
        int minlength = Integer.MAX_VALUE;

        for(int high = 0; high < n; high++) {

            // Add the current element to the window sum
            sum = sum + nums[high];

            // Shrink the window while sum is greater than or equal to target
            while(sum >= target) {

                // Calculate current window length
                int length = high - low + 1;

                // Update minimum length
                minlength = Math.min(length, minlength);

                // Remove the leftmost element from the sum
                sum = sum - nums[low];

                // Move the left pointer forward
                low++;
            }
        }

        // If no valid subarray was found, return 0
        if(minlength == Integer.MAX_VALUE) {
            return 0;
        }

        return minlength;
    }
}
