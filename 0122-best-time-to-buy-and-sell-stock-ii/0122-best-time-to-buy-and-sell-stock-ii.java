class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int bestending = 0;
        int ans = 0;

        for(int i =1; i<n; i++){
            int previousbestending = bestending; 
            int diff = prices[i]-prices[i-1];

            int v1 = previousbestending + diff;
            int v2 = diff;

            bestending = Math.max(v1,v2);
            ans+= Math.max(0,diff);
        }
        return ans;
    }
}