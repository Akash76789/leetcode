class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character,Integer> need = new HashMap<>();
        HashMap<Character,Integer> have = new HashMap<>();

        int m = s1.length();
        int n = s2.length();

        for(int i =0; i<m; i++){
            char ch = s1.charAt(i);
            need.put(ch,need.getOrDefault(ch,0)+1);
        }

        int low = 0;

       for(int high = 0; high<n; high++ ){
        char ch = s2.charAt(high);
         have.put(ch,have.getOrDefault(ch,0)+1);

         while((high-low+1)>m){
            char left = s2.charAt(low);
            have.put(left,have.get(left)-1);
            if(have.get(left)==0){
                have.remove(left);
            }
            low++;

         }
        if((high-low+1)==m){
            if(have.equals(need)){
                return true;
            }
        }
       }
       return false;

        
    }
}