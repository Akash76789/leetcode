class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> f = new HashMap<>();
        int n = nums.length;
        int maxlength= 0;
        int zero = 0;
        int one = 0;
    f.put(0,-1);

        for(int i =0; i<n; i++){
            if(nums[i]==0){
                zero++;
            }
            else{
                one++;
            }
            int diff = one - zero;

            if(f.containsKey(diff)){
                int length = i-f.get(diff);
                maxlength = Math.max(maxlength,length);
            }

            else{
                f.put(diff,i);
            }
        }
        return maxlength;
    }
}