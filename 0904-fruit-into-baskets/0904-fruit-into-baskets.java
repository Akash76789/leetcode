
class Solution {
    public int totalFruit(int[] fruits) {

        // Store fruit types and their frequencies
        HashMap<Integer,Integer> f = new HashMap<>();

        int n = fruits.length;
        int low = 0;
        int maxlength = 0;

        for(int high = 0; high < n; high++) {

            // Add the current fruit to the HashMap
            f.put(fruits[high], f.getOrDefault(fruits[high], 0) + 1);

            // Shrink the window if more than 2 fruit types exist
            while(f.size() > 2) {

                // Decrease the frequency of the leftmost fruit
                f.put(fruits[low], f.get(fruits[low]) - 1);

                // Remove the fruit if its frequency becomes zero
                if(f.get(fruits[low]) == 0) {
                    f.remove(fruits[low]);
                }

                // Move the left pointer forward
                low++;
            }

            // Calculate the current window length
            int length = high - low + 1;

            // Update the maximum window length
            maxlength = Math.max(length, maxlength);
        }

        // Return the maximum number of fruits
        return maxlength;
    }
}
