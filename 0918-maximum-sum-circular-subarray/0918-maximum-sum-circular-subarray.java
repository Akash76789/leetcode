class Solution {
    public int maxsum(int[]nums){
        int n = nums.length;
        int bestending = nums[0];
        int ans = nums[0];

        for(int i =1; i<n; i++){
            int previousbestending = bestending;
            
            int v1 = previousbestending+ nums[i];
            int v2 = nums[i];
            bestending = Math.max(v1,v2);

            ans = Math.max(ans,bestending);
        }
        return ans;
    }
    public int minsum(int[]nums){
        int n = nums.length;
        int bestending = nums[0];
        int ans = nums[0];

        for(int i =1; i<n;i++){
            int previousbestending = bestending;

            int v1 = previousbestending + nums[i];
            int v2 = nums[i];
            bestending = Math.min(v1,v2);
            ans =Math.min(bestending,ans);
        }
        return ans;
    }
    public int maxSubarraySumCircular(int[] nums) {
       int n = nums.length;

       int A1 = minsum(nums); // maxsum for circular array 
       int A2 = maxsum(nums); // max sum for normal array 
       if(A2<0){
        return A2;
       }
      
       int totalsum = 0;

       for(int i =0; i<n;i++){
        totalsum+= nums[i];
       }

       int A3 = totalsum - A1;
      
       return Math.max(A3,A2);

    }
}
