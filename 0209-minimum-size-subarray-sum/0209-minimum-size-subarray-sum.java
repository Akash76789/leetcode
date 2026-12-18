class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        HashMap<Integer,Integer> f = new HashMap<>();
        int sum = 0;
        int n = nums.length;
        int low = 0;
      int minlength= Integer.MAX_VALUE;
        for(int high = 0; high<n; high++){
          sum = sum + nums[high];

        while(sum>=target){
            int length = high - low+1;
            minlength = Math.min(length, minlength);
            sum = sum - nums[low];
            low++; 
        }

        }
    if(minlength== Integer.MAX_VALUE){
        return 0;
    }
    return minlength;
    }
}