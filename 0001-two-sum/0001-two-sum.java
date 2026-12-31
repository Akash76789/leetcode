class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> f = new HashMap<>();
        int n = nums.length;

        for(int i =0; i<n;i++){
            f.put(nums[i],i);
        }
        
        for(int i =0; i<n; i++){
            int required = target - nums[i];
            if(f.containsKey(required)){

                if(f.get(required)!=i){
                return new int[]{i,f.get(required)};
            }
            }
          
        }
        return new int []{-1,-1};
    }
}