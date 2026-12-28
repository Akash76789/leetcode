
class Solution {
    public int maximumSum(int[] nums) {

        int n = nums.length;

        // Normal Kadane:
        // Maximum subarray sum ending at current index
        // without deleting any element.
        int nodelete = nums[0];

        // Maximum subarray sum ending at current index
        // with at most one deletion.
        int onedelete = Integer.MIN_VALUE;

        // Overall maximum subarray sum
        int ans = nums[0];

        for(int i = 1; i < n; i++){

            // Store previous values before updating
            int previousnodelete = nodelete;
            int previousonedelete = onedelete;

            // Case 1: No deletion
            nodelete = Math.max(
                previousnodelete + nums[i],
                nums[i]
            );

            // Case 2: One deletion

            // Option 1: Delete the current element
            int v1 = previousnodelete;

            // Option 2: Already deleted one element earlier
            int v2 = Integer.MIN_VALUE;

            if(previousonedelete != Integer.MIN_VALUE){
                v2 = previousonedelete + nums[i];
            }

            // Select the maximum of both possibilities
            onedelete = Math.max(v1, v2);

            // Update the overall maximum answer
            ans = Math.max(ans, Math.max(nodelete, onedelete));
        }

        return ans;
    }
}
