class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> f = new HashMap<>();
        int n = nums.length;

    f.put(0,-1);
    int sum = 0;

    for(int i =0; i<n; i++){
        sum+= nums[i];

        int rem = sum %k;
        if(rem<0){
            rem+= k;
        }

        if(f.containsKey(rem)){
            int length = i - f.get(rem);
            if(length>=2){
                return true;
            }
       
        }
         else{
           f.put(rem,i);
        } 
       
       
    }
     return false;
}
}