class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>f = new HashMap<>();
      int n = nums.length;
      int sum = 0;
      int count = 0;
        f.put(0,1);
      for(int i =0;i<n; i++){
        sum+=nums[i];
       // current - previous = k
       int required = sum-k;
     

       if(f.containsKey(required)){
        count+=f.get(required);
       }
       f.put(sum,f.getOrDefault(sum,0)+1);
      }
      return count;
    }
}