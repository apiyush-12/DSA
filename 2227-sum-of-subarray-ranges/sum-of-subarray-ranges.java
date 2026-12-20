class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long answer=0;
        for(int i=0; i<n; i++){
            int maxV = nums[i], minV = nums[i];
            for(int j=i; j<n; j++){
                maxV = Math.max(maxV, nums[j]);
                minV = Math.min(minV, nums[j]);
                answer += maxV-minV;
            }
        }
        return answer;
    }
}