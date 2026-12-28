class NumArray {

    // Array to store prefix sums
    int[] prefix;

    // Constructor: Runs when a NumArray object is created
    public NumArray(int[] nums) {

        int n = nums.length;

        // Create prefix array of the same size as nums
        prefix = new int[n];

        // First prefix sum is the first element itself
        prefix[0] = nums[0];

        // Calculate prefix sum for every index
        for (int i = 1; i < n; i++) {

            // Current prefix sum =
            // Previous prefix sum + Current element
            prefix[i] = prefix[i - 1] + nums[i];
        }
    }

    // Returns the sum of elements from index left to right
    public int sumRange(int left, int right) {

        // Case 1: If left is 0
        // We don't need to subtract anything
        if (left == 0) {

            // Prefix sum directly gives the answer
            return prefix[right];
        }

        // Case 2: If left is greater than 0
        // Subtract the prefix sum before left
        // to get only the required range sum
        return prefix[right] - prefix[left - 1];
    }
}

