
import java.util.HashMap;

class Solution {
    public int findMaxLength(int[] nums) {

        // Store difference and its first occurrence index
        HashMap<Integer, Integer> f = new HashMap<>();

        int zero = 0;
        int one = 0;

        // Store maximum length of subarray
        int maxlength = 0;

        // Initially, difference is 0 at imaginary index -1
        f.put(0, -1);

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            // Count zeros and ones
            if (nums[i] == 0) {
                zero++;
            }
            else {
                one++;
            }

            // Calculate difference between ones and zeros
            int diff = one - zero;

            // If the same difference appeared before
            if (f.containsKey(diff)) {

                // Calculate length of subarray
                int length = i - f.get(diff);

                // Update maximum length
                maxlength = Math.max(length, maxlength);
            }

            // If difference appears for the first time,
            // store its index
            else {
                f.put(diff, i);
            }
        }

        // Return maximum length of subarray
        return maxlength;
    }
}
