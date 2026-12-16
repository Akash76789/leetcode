class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character,Integer> f = new HashMap<>();

        int n = s.length();
        int low = 0;
        int maxFreq = 0;
        int maxlength = 0;

        for(int high = 0; high < n; high++) {

            // Get current character
            char ch = s.charAt(high);

            // Increase character frequency
            f.put(ch, f.getOrDefault(ch, 0) + 1);

            // Update maximum frequency
            maxFreq = Math.max(maxFreq, f.get(ch));

            // Check if replacements required exceed k
            while((high - low + 1) - maxFreq > k) {

                // Get leftmost character
                char left = s.charAt(low);

                // Decrease its frequency
                f.put(left, f.get(left) - 1);

                // Remove character if frequency becomes 0
                if(f.get(left) == 0) {
                    f.remove(left);
                }

                // Shrink the window
                low++;
            }

            // Calculate current window length
            int length = high - low + 1;

            // Update maximum window length
            maxlength = Math.max(length, maxlength);
        }

        return maxlength;
    }
}
