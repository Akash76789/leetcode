
import java.util.HashMap;

class Solution {
    public int findMaxLength(int[] nums) {

        // HashMap stores:
        // Key   = Difference (one - zero)
        // Value = First index where this difference appeared
        HashMap<Integer, Integer> f = new HashMap<>();

        int n = nums.length;

        // Stores the maximum length of a valid subarray
        int maxlength = 0;

        // Counts the number of zeros and ones
        int zero = 0;
        int one = 0;

        // Initially, the difference is 0 before the array starts.
        // We use index -1 to represent the imaginary position
        // before the first element (index 0).
        f.put(0, -1);

        // Traverse the complete array
        for (int i = 0; i < n; i++) {

            // If the current element is 0,
            // increase the zero count
            if (nums[i] == 0) {
                zero++;
            }

            // Otherwise, the current element is 1,
            // so increase the one count
            else {
                one++;
            }

            // Calculate the difference between ones and zeros
            int diff = one - zero;

            // Check whether this difference has appeared before
            if (f.containsKey(diff)) {

                // Same difference means:
                // Current difference - Previous difference = 0
                //
                // Therefore, the subarray between these two
                // indices contains an equal number of zeros and ones.
                //
                // Calculate the length of that subarray.
                int length = i - f.get(diff);

                // Update the maximum length
                maxlength = Math.max(maxlength, length);
            }

            else {

                // If this difference appears for the first time,
                // store its index in the HashMap.
                //
                // We store only the first occurrence because
                // an earlier index gives a longer subarray.
                f.put(diff, i);
            }
        }

        // Return the maximum length of a contiguous subarray
        // containing an equal number of zeros and ones
        return maxlength;
    }
}
