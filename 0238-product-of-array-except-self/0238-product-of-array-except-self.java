class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int [] ans = new int[n];

    // leftprod or prefixprod = product of all element before the current index 
    // rightprod or suffixprod = product of all element after the currrent index 
    // ans[i] = prefixprod * suffixprod[i];

    int prefixprod = 1; 

    for(int i =0; i<n; i++){
        ans[i] = prefixprod;
        prefixprod = prefixprod * nums[i];
    }

    int suffixprod = 1;
     for(int i =n-1; i>=0; i--){
        ans[i] = ans[i]* suffixprod;
        suffixprod = suffixprod * nums[i];
     }
     return ans;
    }
}