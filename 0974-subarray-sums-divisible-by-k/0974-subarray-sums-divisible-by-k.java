
import java.util.HashMap;

class Solution {
    public int subarraysDivByK(int[] nums, int k) {

        int n = nums.length;

        // HashMap stores:
        // Remainder -> Frequency of that remainder
        HashMap<Integer, Integer> f = new HashMap<>();

        int sum = 0;       // Current prefix sum
        int count = 0;     // Total number of valid subarrays

        // Initially, prefix sum is 0.
        // Its remainder is also 0.
        // This handles subarrays starting from index 0.
        f.put(0, 1);

        // Traverse the array
        for (int i = 0; i < n; i++) {

            // Step 1: Calculate current prefix sum
            sum += nums[i];

            // Step 2: Calculate remainder of prefix sum
            int rem = sum % k;

            // Step 3: Handle negative remainder
            // Java can return a negative remainder.
            // We convert it into a positive remainder.
            if (rem < 0) {
                rem += k;
            }

            // Step 4: Check whether the same remainder
            // has appeared in the HashMap before.
            if (f.containsKey(rem)) {

                // Every previous occurrence of this remainder
                // gives one subarray whose sum is divisible by k.
                count += f.get(rem);
            }

            // Step 5: Update the frequency of this remainder
            // If remainder already exists, increase its frequency.
            // Otherwise, insert it with frequency 1.
            f.put(rem, f.getOrDefault(rem, 0) + 1);
        }

        // Return total number of valid subarrays
        return count;
    }
}
