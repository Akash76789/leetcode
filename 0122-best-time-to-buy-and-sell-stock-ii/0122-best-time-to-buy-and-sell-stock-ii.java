class Solution {
    public int maxProfit(int[] prices) {

        int n = prices.length;

        // Stores the total profit from all transactions
        int ans = 0;

        // Start from the second day
        // because we compare today's price with yesterday's price
        for(int i = 1; i < n; i++) {

            // Calculate the difference between today's and yesterday's price
            int diff = prices[i] - prices[i-1];

            // If today's price is greater than yesterday's price,
            // we have a positive profit
            if(diff > 0) {

                // Add this positive difference to total profit
                ans += diff;
            }
        }

        // Return the maximum total profit
        return ans;
    }
}