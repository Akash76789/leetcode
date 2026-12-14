class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer>f = new HashMap<>();
        int n = s.length();
        int low = 0;
        int maxlength = 0;
    
    
    for(int high = 0; high<n; high++){
        char ch = s.charAt(high);
        
        f.put(ch,f.getOrDefault(ch,0)+1);
            int k = high - low +1;
        
        while(f.size()<k){
            char left = s.charAt(low);
            f.put(left,f.get(left)-1);
            if(f.get(left)==0){
                f.remove(left);
            }
            low++;
            k = high - low +1;
        }
        
        if(f.size()==k){ // all element are unique
        maxlength = Math.max(maxlength,k);

        }  
        
    }
    return maxlength;


    }
}