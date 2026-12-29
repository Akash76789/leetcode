
import java.util.HashMap;

class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> f = new HashMap<>();

        int n = nums.length;
        int sum = 0;

        // Initial remainder 0 at imaginary index -1
        f.put(0, -1);

        for (int i = 0; i < n; i++) {

            // Calculate prefix sum
            sum += nums[i];

            // Find remainder
            int rem = sum % k;

            // If remainder is negative, convert it to positive
            if (rem < 0) {
                rem += Math.abs(k);
            }

            // If same remainder appeared before
            if (f.containsKey(rem)) {

                // Calculate subarray length
                int length = i - f.get(rem);

                // Subarray must have at least 2 elements
                if (length >= 2) {
                    return true;
                }
            }

            // Store only the first occurrence
            else {
                f.put(rem, i);
            }
        }

        return false;
    }
}
