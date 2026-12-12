class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);
        int gap = Integer.MAX_VALUE, ans = 0;
        for(int i=0; i<n; i++){
            int L = i+1, R = n-1;
            while(L<R){
                int currSum = nums[i]+nums[R]+nums[L];
                if(currSum == target){
                    return currSum;
                }else if(currSum < target){
                    L++;
                }else{
                    R--;
                }
                int currGap = Math.abs(currSum - target);
                if(currGap < gap){
                    gap = currGap;
                    ans = currSum;
                }
            }
        }
        return ans;
    }
}