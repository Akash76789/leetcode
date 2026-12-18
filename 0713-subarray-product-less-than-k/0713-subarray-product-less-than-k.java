class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k<=1){
            return 0;
        }

        int n = nums.length;
        int product = 1;
        int low = 0;
        int number = 0;

        for(int high = 0; high<n; high++){
            product = product * nums[high];
            while(product>=k){
              product = product / nums[low];
              low++;
            }
        int length = high - low +1; // winodw size
        number = number + length;
        }
        return number;
    }
}