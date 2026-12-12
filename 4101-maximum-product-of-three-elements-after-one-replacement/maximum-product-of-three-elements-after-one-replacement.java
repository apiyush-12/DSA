class Solution {
    public long maxProduct(int[] nums) {
        int x = 0, max = 0, smax = 0;
        for(int ele : nums){
            x = Math.abs(ele);
            if(x > max){
                smax = max;
                max = x;
            }else if(x > smax) smax = x;
        }
        return (long)max*smax*100000;
    }
}