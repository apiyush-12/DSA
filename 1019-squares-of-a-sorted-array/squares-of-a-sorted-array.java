class Solution {
    public int[] sortedSquares(int[] nums) {
        int L = 0, n = nums.length, R = n-1, i=n-1;
        int[] res = new int[n];
        while(0 <= i){
            int leftNum = nums[L]*nums[L];
            int rightNum = nums[R]*nums[R];
            if(leftNum < rightNum){
                res[i--] = rightNum;
                R--;
            }else{
                res[i--] = leftNum;
                L++;
            }
        }
        return res;
    }
}