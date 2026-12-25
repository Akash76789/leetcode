class Solution {
    public int subarraysDivByK(int[] nums, int k) {
      HashMap<Integer,Integer>f = new HashMap<>();
      int n = nums.length;

      int sum = 0; // current prefix sum 
      int count = 0; // number of valid subarrays 
      f.put(0,1);

      for(int i =0; i<n; i++){
         sum = sum + nums[i];

         int rem = sum %k;
         if(rem<0){
            rem+= k;
         }

         if(f.containsKey(rem)){
          count+= f.get(rem);
         }

         f.put(rem,f.getOrDefault(rem,0)+1);

      }
      return count;

    }
}