class Solution {

    // Kadane's Algorithm to find Maximum Subarray Sum
    public int maxsum(int[] nums) {

        int n = nums.length;

        // Maximum subarray sum ending at the first index
        int bestending = nums[0];

        // Stores the overall maximum subarray sum
        int ans = nums[0];

        for (int i = 1; i < n; i++) {

            // Store the previous bestending value
            int previousbestending = bestending;

            // Option 1: Extend the previous subarray by adding current element
            int v1 = previousbestending + nums[i];

            // Option 2: Start a new subarray from the current element
            int v2 = nums[i];

            // Choose the maximum of both options
            bestending = Math.max(v1, v2);

            // Update the overall maximum sum
            ans = Math.max(ans, bestending);
        }

        return ans;
    }


    // Kadane's Algorithm to find Minimum Subarray Sum
    public int minsum(int[] nums) {

        int n = nums.length;

        // Minimum subarray sum ending at the first index
        int bestending = nums[0];

        // Stores the overall minimum subarray sum
        int ans = nums[0];

        for (int i = 1; i < n; i++) {

            // Store the previous bestending value
            int previousbestending = bestending;

            // Option 1: Extend the previous subarray
            int v1 = previousbestending + nums[i];

            // Option 2: Start a new subarray from current element
            int v2 = nums[i];

            // Choose the minimum of both options
            bestending = Math.min(v1, v2);

            // Update the overall minimum sum
            ans = Math.min(ans, bestending);
        }

        return ans;
    }


    public int maxSubarraySumCircular(int[] nums) {

        int n = nums.length;

        // A1 = Minimum subarray sum
        int A1 = minsum(nums);

        // A2 = Maximum normal subarray sum
        int A2 = maxsum(nums);


        // Calculate the sum of all array elements
        int totalsum = 0;

        for (int i = 0; i < n; i++) {

            totalsum += nums[i];
        }


        // If maximum sum is negative,
        // all elements are negative.
        // In this case, circular sum would incorrectly become 0.
        if (A2 < 0) {

            return A2;
        }


        // A3 = Maximum circular subarray sum
        // Remove the minimum subarray from the total sum
        int A3 = totalsum - A1;


        // Compare normal maximum sum and circular maximum sum
        return Math.max(A3, A2);
    }
}