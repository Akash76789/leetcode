class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int prefixprod = 1;
        int [] ans = new int[n];

//  calculate prefix product 
        for(int i =0; i<n; i++){
            ans[i] = prefixprod;
            prefixprod =  prefixprod * nums[i];
        }

        int suffixprod = 1;
        for(int i =n-1; i>=0; i--){
            ans[i] = ans[i] * suffixprod;
            suffixprod = suffixprod * nums[i];
        }
        return ans;
    }
}