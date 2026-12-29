class Solution {
    public int maxProfit(int[] prices) {

        int n = prices.length;

        // Stores the maximum profit ending at the current index
        int bestending = 0;

        // Stores the overall maximum profit
        int ans = 0;

        // Start from index 1 because we compare today's price
        // with the previous day's price
        for(int i = 1; i < n; i++) {

            // Calculate the difference between today's and yesterday's price
            int diff = prices[i] - prices[i-1];

            // Store the previous bestending value
            int previousbestending = bestending;

            // Option 1: Extend the previous subarray by adding current difference
            int v1 = previousbestending + diff;

            // Option 2: Start a new subarray from the current difference
            int v2 = diff;

            // Choose the maximum between extending and starting a new subarray
            bestending = Math.max(v1, v2);

            // Update the overall maximum profit
            ans = Math.max(ans, bestending);
        }

        // Return maximum profit
        // If no profit is possible, ans remains 0
        return ans;
    }
}