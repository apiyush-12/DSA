class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length-1;
        int maxA = 0;
        while(left < right){
            int h = Math.min(height[left], height[right]);
            int w = right - left;
            maxA = Math.max(maxA, h*w);
            if(height[left] < height[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxA;
    }
}