// class Solution {
//     public long subArrayRanges(int[] nums) {
//         int n = nums.length;
//         long answer=0;
//         for(int i=0; i<n; i++){
//             int maxV = nums[i], minV = nums[i];
//             for(int j=i; j<n; j++){
//                 maxV = Math.max(maxV, nums[j]);
//                 minV = Math.min(minV, nums[j]);
//                 answer += maxV-minV;
//             }
//         }
//         return answer;
//     }
// }


// class Solution{
//     public long subArrayRanges(int[] nums){
//         int n = nums.length;
//         long maxSum = 0;
//         long minSum = 0;
//         int[] stack = new int[n];
//         int top = -1;
//         for(int i=0; i<=n; i++){
//             while(top >= 0 && (i==n || nums[stack[top]] < nums[i])){
//                 int index = stack[top--];
//                 int left = top >= 0 ? stack[top] : -1;
//                 int right = i;
//                 long count = (long) (index - left)*(right-index);
//                 maxSum += nums[index]*count;
//             }
//             if(i<n) stack[++top] = i;
//         }
//         top = -1;
//         for(int i=0; i<=n; i++){
//             while(top >= 0 && (i==n || nums[stack[top]] > nums[i])){
//                 int index = stack[top--];
//                 int left = top >= 0 ? stack[top] : -1;
//                 int right = i;
//                 long count = (long) (index - left)*(right-index);
//                 minSum += nums[index]*count;
//             }
//             if(i<n) stack[++top] = i;
//         }
//         return maxSum - minSum;
//     }
// }


class Solution{
    public long subArrayRanges(int[] nums){
        int n = nums.length;
        long maxSum = 0;
        long minSum = 0;
        int[] stack = new int[n];
        int top = -1;
        for(int i=0; i<=n; i++){
            while(top >= 0 && (i == n || nums[stack[top]] < nums[i])){
                int index = stack[top--];
                int left = top >= 0 ? stack[top] : -1;
                int right = i;
                long count = (long) (index - left)*(right-index);
                maxSum += nums[index]*count;
            }
            if(i<n) stack[++top] = i;
        }
        top = -1;
        for(int i=0; i<=n; i++){
            while(top >= 0 && (i==n || nums[stack[top]] > nums[i])){
                int index = stack[top--];
                int left = top >= 0 ? stack[top] : -1;
                int right = i;
                long count = (long) (index-left)*(right-index);
                minSum += nums[index]*count;
            }
            if(i<n) stack[++top] = i;
        }
        return maxSum - minSum;
    }
}