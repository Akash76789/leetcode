
class Solution {
    public int pivotIndex(int[] nums) {

        int n = nums.length;

        int left = 0; // Stores the sum of elements on the left
        int sum = 0;  // Stores the total sum of the array

        // Step 1: Calculate the total sum of the array
        for (int i = 0; i < n; i++) {
            sum += nums[i];
        }

        // Step 2: Traverse the array to find the pivot index
        for (int i = 0; i < n; i++) {

            // Add the previous element to the left sum
            // No element exists on the left of index 0
            if (i > 0) {
                left += nums[i - 1];
            }

            // Calculate the right sum
            // Total sum = Left sum + Current element + Right sum
            int right = sum - left - nums[i];

            // Check whether left sum and right sum are equal
            if (left == right) {
                return i;
            }
        }

        // No pivot index found
        return -1;
    }
}
