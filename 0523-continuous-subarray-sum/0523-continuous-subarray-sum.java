class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> f = new HashMap<>();
        int n = nums.length;
        int sum = 0;
        int length = 0;
        f.put(0,-1);

        for(int i =0; i<n; i++){
          sum+= nums[i];
          int rem = sum %k;

          if(f.containsKey(rem)){
            length = i-f.get(rem);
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