class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int bestending = 0;
        int ans = 0;

        for(int i =1; i<n; i++){
            int diff = prices[i]-prices[i-1];
            int perviousbestending = bestending;
            int v1 = perviousbestending + diff;
            int v2 = diff;

            bestending = Math.max(v1,v2);
            ans = Math.max(ans,bestending);
            
        }
        return ans;
    }
}