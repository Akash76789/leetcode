class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int low = 0;
        int high = n-1;
        int maxwater = Integer.MIN_VALUE;
        while(low<high){
            maxwater = Math.max(maxwater,Math.min(height[low],height[high])* (high-low));
            if(height[low]<=height[high]){
                low++;
            }
            else{
                high--;
            }
        }
        return maxwater;
    }
}