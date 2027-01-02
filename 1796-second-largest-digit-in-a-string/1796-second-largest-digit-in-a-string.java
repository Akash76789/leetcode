class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int firstmax = -1;
        int secondmax = -1;


        for(int i =0; i<n; i++){
            char ch = s.charAt(i);

            if(ch>='0' && ch<='9'){
                int num = ch - '0';

                firstmax = Math.max(num,firstmax);
            }
        }

        for(int i =0; i<n; i++){
            char ch = s.charAt(i);

            if(ch>='0' && ch<='9'){
                int num = ch - '0';

             if(num<firstmax){
                secondmax = Math.max(num,secondmax);
            }
        }
        
    }
    return secondmax;
}
}