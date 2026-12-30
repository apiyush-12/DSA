// class Solution {
//     public int[] dailyTemperatures(int[] temperatures) {
//         int n = temperatures.length;
//         Stack<Integer> stack  = new Stack<>();
//         int[] res = new int[n];
//         for(int i=0; i<n; i++){
//             while(!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]){
//                 int diff = i - stack.peek();
//                 res[stack.pop()] = diff;
//             }
//             stack.push(i);
//         }
//         while(!stack.isEmpty()){
//             res[stack.pop()] = 0;
//         }
//         return res;
//     }
// }


class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        Deque<Integer> stack = new ArrayDeque<>();
        int[] result = new int[n];
        for(int i = 0; i < n; i++) {
            while(!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                result[stack.peek()] = i - stack.peek();
                stack.pop();
            }
            stack.push(i);
        }
        return result;
    }
}