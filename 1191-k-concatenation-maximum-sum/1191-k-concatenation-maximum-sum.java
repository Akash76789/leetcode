
class Solution {
    public int kConcatenationMaxSum(int[] arr, int k) {

        int n = arr.length;

        long sum = 0;

        long prefix = 0;
        long maxprefix = 0;

        long suffix = 0;
        long maxsuffix = 0;

        long bestending = 0;
        long res = 0;

        // ------------------------------------------------
        // STEP 1: Calculate total sum, maximum prefix sum
        // and maximum subarray sum using Kadane's algorithm
        // ------------------------------------------------

        for (int i = 0; i < n; i++) {

            // Calculate the total sum of the original array
            sum += arr[i];

            // Calculate the prefix sum
            // Prefix always starts from index 0
            prefix += arr[i];

            // Store the maximum prefix sum
            maxprefix = Math.max(prefix, maxprefix);


            // Kadane's Algorithm

            // Option 1: Extend the previous subarray
            long v1 = bestending + arr[i];

            // Option 2: Start a new subarray from current index
            long v2 = arr[i];

            // Maximum subarray sum ending at current index
            bestending = Math.max(v1, v2);

            // Store the overall maximum subarray sum
            res = Math.max(res, bestending);
        }


        // ------------------------------------------------
        // STEP 2: Calculate maximum suffix sum
        // ------------------------------------------------

        // Traverse from the last index towards index 0
        // Suffix always ends at index n-1
        for (int i = n - 1; i >= 0; i--) {

            // Keep adding elements from right to left
            suffix += arr[i];

            // Store the maximum suffix sum
            maxsuffix = Math.max(suffix, maxsuffix);
        }


        // ------------------------------------------------
        // STEP 3: If k = 1, only one copy of the array exists
        // So, Kadane's result is the final answer
        // ------------------------------------------------

        if (k == 1) {
            return (int) (res % 1000000007);
        }


        // ------------------------------------------------
        // STEP 4: Calculate the contribution of middle copies
        // ------------------------------------------------

        // We use k-2 because:
        // One copy is used for the suffix
        // One copy is used for the prefix
        //
        // If total array sum is negative, we take 0
        // because adding negative middle copies decreases the sum

        long middlesum = Math.max(sum, 0) * (k - 2);


        // ------------------------------------------------
        // STEP 5: Calculate maximum subarray crossing copies
        // ------------------------------------------------

        // Maximum suffix of first copy
        // + Complete middle copies
        // + Maximum prefix of last copy

        long crossum = maxsuffix + middlesum + maxprefix;


        // ------------------------------------------------
        // STEP 6: Find the final maximum sum
        // ------------------------------------------------

        // The answer can be:
        // 1. Maximum subarray inside one copy (res)
        // 2. Maximum subarray crossing multiple copies (crossum)

        long ans = Math.max(crossum, res);


        // Return answer modulo 10^9 + 7
        return (int) (ans % 1000000007);
    }
}
