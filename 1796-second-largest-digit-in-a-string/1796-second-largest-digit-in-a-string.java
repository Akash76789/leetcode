class Solution {
    public int secondHighest(String s) {
        int n = s.length();

        int firstmax = -1;
        int secondmax = -1;

        for(int i =0; i<n; i++){
            char ch = s.charAt(i);
            int num = ch;
            if(num>=48 && num<=57){
               int  max = num;
                if(max>firstmax){
                    firstmax = num;
                }
            }
        }

        for(int i =0; i<n; i++){
            char ch = s.charAt(i);
            int num = ch;

            if(num>=48 && num<=57){
                if(num<firstmax){
                    secondmax = Math.max(num,secondmax);
                }
            }

        }
        if(secondmax == -1){
            return -1;
        }
        int num = secondmax - 48;
        return num;
        
    }
}