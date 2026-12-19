import java.util.HashMap;

class Solution {
    public String minWindow(String s, String t) {

        // need stores the required frequency of each character in t
        HashMap<Character, Integer> need = new HashMap<>();

        // have stores the frequency of characters in the current window of s
        HashMap<Character, Integer> have = new HashMap<>();

        int m = s.length();
        int n = t.length();

        // If t is empty or s is smaller than t, no answer is possible
        if (n == 0 || m < n) {
            return "";
        }

        // Step 1: Store the frequency of every character in t
        for (int i = 0; i < n; i++) {
            char ch = t.charAt(i);

            need.put(ch, need.getOrDefault(ch, 0) + 1);
        }

        // low represents the starting index of the current window
        int low = 0;

        // formed counts how many distinct required characters
        // have reached their required frequency
        int formed = 0;

        // Stores the length of the smallest valid window found
        int minlength = Integer.MAX_VALUE;

        // Stores the starting index of the smallest valid window
        int startindex = 0;

        // Step 2: Expand the window using high
        for (int high = 0; high < m; high++) {

            char ch = s.charAt(high);

            // Add the current character to the window
            have.put(ch, have.getOrDefault(ch, 0) + 1);

            // Check whether this character is required
            // and has reached exactly its required frequency
            if (need.containsKey(ch) &&
                have.get(ch).equals(need.get(ch))) {

                formed++;
            }

            // Step 3: If all required characters are satisfied,
            // try to make the window smaller
            while (formed == need.size()) {

                // Calculate the current window length
                int length = high - low + 1;

                // Update the answer if this window is smaller
                if (length < minlength) {

                    minlength = length;

                    // Save the starting index of the best window
                    startindex = low;
                }

                // Get the leftmost character of the current window
                char left = s.charAt(low);

                // Before removing it, check whether its frequency
                // is exactly equal to the required frequency
                if (need.containsKey(left) &&
                    have.get(left).equals(need.get(left))) {

                    // Removing this character will make the window invalid
                    formed--;
                }

                // Decrease the frequency of the leftmost character
                have.put(left, have.get(left) - 1);

                // If its frequency becomes zero, remove it from the map
                if (have.get(left) == 0) {
                    have.remove(left);
                }

                // Move the starting point of the current window forward
                low++;
            }
        }

        // Step 4: If no valid window was found, return an empty string
        if (minlength == Integer.MAX_VALUE) {
            return "";
        }

        // Extract the smallest window from the original string
        // End index is exclusive in Java substring()
        return s.substring(startindex, startindex + minlength);
    }
}