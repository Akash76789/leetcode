
class Solution {
    public int maxProduct(int[] nums) {
        //both minending and maxending are bestending it depnds on nums[i] if positive maxending is bestending and if negative minending is bestending 

        // Store the length of the array
        int n = nums.length;

        // maxending stores the maximum product of a
        // contiguous subarray ending at the current index.
        // Initially, only the first element is considered.
        int maxending = nums[0];

        // minending stores the minimum product of a
        // contiguous subarray ending at the current index.
        // We need this because multiplying a negative number
        // by a negative product can give a positive product.
        int minending = nums[0];

        // ans stores the maximum product found
        // in the entire array so far.
        int ans = nums[0];

        // Start from index 1 because index 0
        // is already considered in all three variables.
        for(int i = 1; i < n; i++){

            // Option 1:
            // Start a new subarray from the current element.
            int v1 = nums[i];

            // Option 2:
            // Extend the previous maximum product subarray
            // by multiplying it with the current element.
            int v2 = maxending * nums[i];

            // Option 3:
            // Extend the previous minimum product subarray
            // by multiplying it with the current element.
            int v3 = minending * nums[i];

            // Find the maximum among all three possibilities.
            // This gives the maximum product ending at index i.
            maxending = Math.max(v1, Math.max(v2, v3));

            // Find the minimum among all three possibilities.
            // This gives the minimum product ending at index i.
            minending = Math.min(v1, Math.min(v2, v3));

            int bestending = Math.max(maxending,minending);

            // Update the overall maximum product.
            // maxending is the best product ending at current index.
            ans = Math.max(ans, bestending);
        }

        // Return the maximum product subarray.
        return ans;
    }
}
