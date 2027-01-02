class Solution {
    public int secondHighest(String s) {

        int n = s.length();

        int firstmax = -1;
        int secondmax = -1;

        // First loop: Find the highest digit using ASCII values
        for(int i = 0; i < n; i++) {

            char ch = s.charAt(i);

            // Convert character into its ASCII integer value
            int num = ch;

            // Check whether ASCII value belongs to digits (48-57)
            if(num >= 48 && num <= 57) {

                // Update highest digit
                if(num > firstmax) {
                    firstmax = num;
                }
            }
        }

        // Second loop: Find the second highest distinct digit
        for(int i = 0; i < n; i++) {

            char ch = s.charAt(i);

            // Get ASCII value of character
            int num = ch;

            // Check whether character is a digit
            if(num >= 48 && num <= 57) {

                // Consider only digits smaller than the highest digit
                if(num < firstmax) {

                    // Update second highest digit
                    secondmax = Math.max(num, secondmax);
                }
            }
        }

        // If second highest digit does not exist
        if(secondmax == -1) {
            return -1;
        }

        // Convert ASCII value into actual integer digit
        return secondmax - 48;
    }
}