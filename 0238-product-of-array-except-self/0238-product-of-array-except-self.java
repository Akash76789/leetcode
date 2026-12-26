
class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;

        // Create answer array
        int[] ans = new int[n];

        // prefixprod = product of all elements before current index
        int prefixprod = 1;

        // STEP 1: Calculate prefix (left) products
        for (int i = 0; i < n; i++) {

            // Store the product of all elements before index i
            ans[i] = prefixprod;

            // Include current element for the next index
            prefixprod = prefixprod * nums[i];
        }

        // suffixprod = product of all elements after current index
        int suffixprod = 1;

        // STEP 2: Calculate suffix (right) products
        for (int i = n - 1; i >= 0; i--) {

            // Final formula:
            // ans[i] = prefixprod * suffixprod
            // Here, ans[i] already stores the prefix product
            // So multiply it with suffixprod
            ans[i] = ans[i] * suffixprod;

            // Include current element for the next index
            suffixprod = suffixprod * nums[i];
        }

        // Return the final answer
        return ans;
    }
}
