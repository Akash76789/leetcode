class Solution {
    public int maxsum(int[] nums){
        int n = nums.length;
        int bestending = nums[0];
        int ans = nums[0];

        for(int i =1; i<n; i++){
            int v1 = nums[i];
            int v2 = bestending + nums[i];
            bestending = Math.max(v1,v2);
            ans = Math.max(ans,bestending);
        }
        return ans;
    }

     public int minsum(int[] nums){
        int n = nums.length;
        int bestending = nums[0];
        int ans = nums[0];

        for(int i =1; i<n; i++){
            int v1 = nums[i];
            int v2 = bestending + nums[i];
            bestending = Math.min(v1,v2);
            ans = Math.min(ans,bestending);
        }
        return ans;
    }

    public int maxAbsoluteSum(int[] nums) {
       
       int maxsum = maxsum(nums);
       int minsum =  minsum(nums);
       return Math.max(Math.abs(maxsum), Math.abs(minsum));
    }
}