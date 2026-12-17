class Solution {
    public int trap(int[] height) {
        // in any index water can be trappped when in left and right higher height is present. if thier is no left max or right max height then height of that building at that index then water cannot be stored
        int n = height.length;
        int left = 0;
        int right = n-1;
        int leftmax = 0;
        int rightmax = 0;
        int ans = 0;

        while(left<right){
            leftmax = Math.max(leftmax,height[left]);
         rightmax = Math.max(rightmax,height[right]);

            if(leftmax<=rightmax){
                ans+=leftmax-height[left];
                left++;
            }
            else{
                ans+= rightmax-height[right];
                right--;
            }
        }
        return ans;
    }
}