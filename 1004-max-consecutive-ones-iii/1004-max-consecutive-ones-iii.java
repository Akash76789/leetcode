
class Solution {
    public int longestOnes(int[] nums, int k) {

        int low = 0;
        int n = nums.length;
        int zerosCount = 0;
        int maxlength = 0;

        // Expand window using high pointer
        for(int high = 0; high < n; high++) {

            // Count zero in current window
            if(nums[high] == 0) {
                zerosCount++;
            }

            // Shrink window if zeros exceed k
            while(zerosCount > k) {

                // Remove zero from the window
                if(nums[low] == 0) {
                    zerosCount--;
                }

                low++;
            }

            // Calculate current window length
            int length = high - low + 1;

            // Update maximum length
            maxlength = Math.max(length, maxlength);
        }

        return maxlength;
    }
}
