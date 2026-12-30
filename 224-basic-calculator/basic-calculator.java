// class Solution {
//     char[] arr;
//     int index = 0;
//     public int calculate(String s) {
//         arr = s.toCharArray();
//         return (int) dfs();
//     }
//     private long dfs(){
//         long sum = 0; 
//         int operator = 1;
//         while(index < arr.length){
//             if(arr[index] == ')'){
//                 break;
//             }else if(arr[index] == '('){
//                 index++;
//                 sum += operator*dfs();
//             }else if(arr[index] == '+'){
//                 operator = 1;
//             }else if(arr[index] == '-'){
//                 operator = -1;
//             }else if(Character.isDigit(arr[index])){
//                 StringBuilder buildNum = new StringBuilder();
//                 while(index < arr.length && Character.isDigit(arr[index])){
//                     buildNum.append(arr[index++]);
//                 }
//                 index--;
//                 sum += Long.parseLong(buildNum.toString()) * operator;
//             }
//             index++;
//         }
//         return sum;
//     }
// }




class Solution {
    public int calculate(String s) {
        Stack<Integer> stack = new Stack<>();
        int result = 0;
        int number = 0;
        int sign = 1;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch>='0' && ch <='9'){
                number = number*10+(ch-'0');
            } else if(ch == '+'){
                result += sign*number;
                number = 0;
                sign = 1;
            } else if(ch == '-'){
                result += sign*number;
                number=0;
                sign = -1;
            } else if(ch == '('){
                stack.push(result);
                stack.push(sign);
                result = 0;
                sign = 1;
            } else if(ch == ')'){
                result += sign*number;
                number = 0;
                result *= stack.pop();
                result += stack.pop();
            }
        }
        return result + sign * number;
    }
}