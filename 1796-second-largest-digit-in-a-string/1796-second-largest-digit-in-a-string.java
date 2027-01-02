class Solution {
    public int secondHighest(String s) {

        int n = s.length();

        int firstmax = -1;
        int secondmax = -1;

        // First loop: Find the highest digit
        for(int i = 0; i < n; i++) {

            char ch = s.charAt(i);

            // Check whether character is a digit (0-9)
            if(ch >= '0' && ch <= '9') {

                // Convert character digit into integer
                int num = ch - '0';

                // Update highest digit
                firstmax = Math.max(firstmax, num);
            }
        }

        // Second loop: Find the second highest distinct digit
        for(int i = 0; i < n; i++) {

            char ch = s.charAt(i);

            if(ch >= '0' && ch <= '9') {

                // Convert character digit into integer
                int num = ch - '0';

                // Consider only digits smaller than the highest digit
                if(num < firstmax) {

                    // Update second highest digit
                    secondmax = Math.max(secondmax, num);
                }
            }
        }

        return secondmax;
    }
}