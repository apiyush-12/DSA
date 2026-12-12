class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new LinkedList<>();
        Arrays.sort(nums);
        int n = nums.length;
        for(int i=0; i<n; i++){
            if(i!=0 && nums[i] == nums[i-1]) continue;
            int L = i+1, R = n - 1;
            while(L < R){
                List<Integer> sub = new LinkedList<>();
                int currSum = nums[i] + nums[L] + nums[R];
                if(currSum == 0){
                    sub.add(nums[i]);
                    sub.add(nums[L]);
                    sub.add(nums[R]);
                    res.add(sub);
                    L++;
                    R--;
                    while(L < R && nums[L] == nums[L-1]) L++;
                    while(L<R && nums[R] == nums[R+1]) R--;
                }else if(currSum < 0){
                    L++;
                }else{
                    R--;
                }
            }
        }
        return res;
    }
}