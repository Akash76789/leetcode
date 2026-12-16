class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> f = new HashMap<>();
        int n = s.length();
        int low = 0;
        int maxFreq = 0;
        int maxlength = 0;

        for(int high = 0; high<n; high++){
            char ch = s.charAt(high);
            f.put(ch,f.getOrDefault(ch,0)+1);
        
            maxFreq = Math.max(maxFreq,f.get(ch));
        
            while( (high - low +1) - maxFreq > k ){
                char left = s.charAt(low);
                f.put(left,f.get(left)-1);
                if(f.get(left)==0){
                    f.remove(left);
                }
                low++;
            }

            int length = high - low +1;
            maxlength = Math.max(length , maxlength);

        }
        return maxlength;
    }
}