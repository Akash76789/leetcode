
class Solution {
    public int maxSubArray(int[] nums) {

        // Store the length of the array
        int n = nums.length;

        // bestending stores the maximum subarray sum
        // that MUST end at the current index.
        // Initially, the only element is nums[0].
        int bestending = nums[0];

        // ans stores the maximum subarray sum
        // found so far in the entire array.
        int ans = nums[0];

        // Start from index 1 because index 0
        // is already considered in bestending and ans.
        for(int i = 1; i < n; i++){

            // Option 1:
            // Extend the previous subarray by adding
            // the current element.
            int v1 = bestending + nums[i];

            // Option 2:
            // Start a completely new subarray
            // from the current element.
            int v2 = nums[i];

            // Choose whichever option gives the
            // maximum subarray sum ending at index i.
            bestending = Math.max(v1, v2);

            // Update the overall maximum answer.
            // Compare the previous answer with the
            // maximum subarray sum ending at current index.
            ans = Math.max(ans, bestending);
        }

        // Return the maximum subarray sum.
        return ans;
    }
}
