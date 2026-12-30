class Solution {
    public int lengthOfLongestSubstring(String s) {
       HashMap<Character,Integer> f = new HashMap<>();
       int n = s.length();
        int low = 0;
        int high = 0;
        int maxlength = Integer.MIN_VALUE;


        for(int i = high; high<n;high++){
            char ch = s.charAt(high);
            f.put(ch,f.getOrDefault(ch,0)+1);
          
            while(f.size()<(high-low+1)){
                char left = s.charAt(low);
                f.put(left,f.get(left)-1);
                if(f.get(left)==0){
                    f.remove(left);
                }
                low++;
            }
            int length = high - low +1;
            maxlength = Math.max(length,maxlength);
        }

        if(maxlength == Integer.MIN_VALUE){
            return 0;
        }
        return maxlength;


    }
}