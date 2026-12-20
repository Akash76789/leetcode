class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
       return atmost(nums,k) - atmost(nums,k-1);
    }

  public int atmost(int[] nums , int k){
    int n = nums.length;
    int low = 0;
    int oddcount = 0;
    int valid = 0;

    for(int high = 0; high<n; high++){
      if(nums[high]%2==1){
        oddcount++;
      }
      while(oddcount>k){
        if(nums[low]%2==1){
            oddcount--;
        }
        low++;
      }
      int length = high - low +1;
      valid = valid + length;
    }
    return valid;
  }
}