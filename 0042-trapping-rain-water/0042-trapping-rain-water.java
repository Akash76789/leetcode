class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int leftmax = 0;
        int rightmax = 0;
        int water = 0;

        int low = 0;
        int high = n-1;

        while(low<high){
            leftmax = Math.max(leftmax,height[low]);
            rightmax = Math.max(rightmax,height[high]);
            if(leftmax <=rightmax){
                water+= Math.min(leftmax,rightmax)-height[low];
                low++;
            }
            else{
                 water+= Math.min(leftmax,rightmax)-height[high];
                high--;
            }
        }
        return water;
    }
}