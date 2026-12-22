class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int left = 0; // varaible for perfix sum 
        int sum = 0; // to calculate sum of original array 


        for(int i =0; i<n; i++ ){
            sum+= nums[i];
        }

        for(int i =0; i<n; i++){
            if(i>0){
            left+= nums[i-1];
            }
            // sum = left + right + nums [i];
            int right = sum - left - nums[i];
            if(left == right){
                return i;
            }
        }
        return -1;
    }
}