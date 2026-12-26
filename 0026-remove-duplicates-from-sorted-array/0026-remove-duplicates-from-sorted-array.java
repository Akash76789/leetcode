class Solution {
    public int removeDuplicates(int[] nums) {
       int n = nums .length;
       int low = 0;
       int high = low+1;
       int k = 1;

       while(high<n){
        if(nums[low]!=nums[high]){
            int temp = nums[low+1];
            nums[low+1]= nums[high];
            nums[high] = temp;
            low++;
            high++;
            k++;
        }
        else{
            high++;
        }
       }
       return k;
    }
}