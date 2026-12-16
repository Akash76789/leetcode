class Solution {
    public int longestOnes(int[] nums, int k) {
        int low = 0;
        int n = nums.length;
        int zerosCount= 0;
        int maxlength = 0;

        for(int high = 0; high<n; high++){
            if(nums[high]==0){
                zerosCount++;
            }

            while(zerosCount>k){
                if(nums[low]==0){
                    zerosCount--;
                }
                 low++;
            }
            int length = high - low + 1 ;
            maxlength = Math.max(length,maxlength);

           
        }
        return maxlength;
    }
}