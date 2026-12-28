class Solution {
    public int maximumSum(int[] nums) {
        int n = nums.length;
        int nodelete= nums[0]; // normal kadane 
        int onedelete = Integer.MIN_VALUE;
        int ans = nums[0];


        for(int i = 1; i<n; i++){

        int previousnodelete = nodelete;
        int previousonedelete = onedelete;



        nodelete = Math.max(previousnodelete+nums[i],nums[i]);

       int v2;
       if(previousonedelete == Integer.MIN_VALUE){
        v2 = nums[i];
       }
       else{
        v2 = previousonedelete + nums[i];
       }
        onedelete = Math.max(v2,previousnodelete);
     ans = Math.max(ans,Math.max(onedelete,nodelete));
        }
        return ans;
    }
}