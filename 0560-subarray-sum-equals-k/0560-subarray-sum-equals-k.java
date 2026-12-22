import java.util.HashMap;

class Solution {
    public int subarraySum(int[] nums, int k) {

        // HashMap stores:
        // Key   = prefix sum
        // Value = frequency (how many times that prefix sum occurred)
        HashMap<Integer, Integer> f = new HashMap<>();

        int n = nums.length;

        // Stores the running prefix sum
        int sum = 0;

        // Counts the number of subarrays whose sum equals k
        int count = 0;

        // Initially, prefix sum 0 has occurred once.
        // This helps us count subarrays starting from index 0.
        f.put(0, 1);

        // Traverse the array
        for (int i = 0; i < n; i++) {

            // Add the current element to the running sum.
            // This gives the current prefix sum.
            sum += nums[i];

            // We know:
            // Current prefix sum - Previous prefix sum = k
            //
            // Therefore:
            // Previous prefix sum = Current prefix sum - k
            int required = sum - k;

            // Check whether the required previous prefix sum exists.
            if (f.containsKey(required)) {

                // Its frequency tells us how many valid subarrays
                // end at the current index.
                count += f.get(required);
            }

            // Store the current prefix sum in the HashMap.
            // If it already exists, increase its frequency by 1.
            f.put(sum, f.getOrDefault(sum, 0) + 1);
        }

        // Return the total number of valid subarrays.
        return count;
    }
}
