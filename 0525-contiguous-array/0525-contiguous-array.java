class Solution {
    public int findMaxLength(int[] nums) {
       HashMap<Integer,Integer> f = new HashMap<>();

       int zero =0;
       int one = 0;
       int maxlength = 0;
       f.put(0,-1);
       int n = nums.length;


       for(int i =0; i<n; i++){
        if(nums[i]==0){
        zero++;
        }
        else{
            one++;
        }

        int diff = one - zero;
        if(f.containsKey(diff)){
            int length = i - f.get(diff);
            maxlength = Math.max(length,maxlength);
        }
        else{
            f.put(diff,i);
        }
        

       }
       return maxlength;

    }
}