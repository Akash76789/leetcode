class Solution {
    public String minWindow(String s, String t) {
        
        HashMap<Character , Integer> need = new HashMap<>();
        HashMap<Character , Integer> have = new HashMap<>();
        
        int m = s.length();
        int n = t.length();

        if(n==0 || m<n){
            return "";
        }

        for(int i =0; i<n; i++){
            char ch = t.charAt(i);
            need.put(ch,need.getOrDefault(ch,0)+1);
        }

        int low = 0;
        int formed = 0;

        int minlength = Integer.MAX_VALUE;
        int startindex = 0;

        for(int high = 0; high<m; high++){
            char ch = s.charAt(high);
            have.put(ch,have.getOrDefault(ch,0)+1);

            if(need.containsKey(ch) && have.get(ch).equals(need.get(ch))){
                formed++;
            }

            while(formed == need.size()){
                int length = high - low +1;

                if(length<minlength){
                    minlength = length;
                    startindex = low;
                }

                char left = s.charAt(low);

                if(need.containsKey(left) && have.get(left).equals(need.get(left))){
                    formed--;
                }

                have.put(left,have.get(left)-1);
                if(have.get(left)==0){
                    have.remove(left);
                }
                low++;
            }
        }
        if(minlength == Integer.MAX_VALUE){
            return "";
        }
        return s.substring(startindex,startindex+minlength);

    }
}