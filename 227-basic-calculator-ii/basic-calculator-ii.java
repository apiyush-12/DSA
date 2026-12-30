// class Solution {
//     public int calculate(String s) {
//         char[] arr = s.toCharArray();
//         Stack<Integer> stack = new Stack<>();
//         char operator = '+';
//         for(int i=0; i<arr.length; i++){
//             if(arr[i] == ' ') continue;
//             if(Character.isDigit(arr[i])){
//                 StringBuilder buildNum = new StringBuilder();
//                 while(i<arr.length && Character.isDigit(arr[i])){
//                     buildNum.append(arr[i++]);
//                 }
//                 i--;
//                 int curNum = Integer.parseInt(buildNum.toString());
//                 if(operator == '-'){
//                     curNum *= -1;
//                 }else if(operator == '*'){
//                     curNum*=stack.pop();
//                 }else if(operator=='/'){
//                     curNum = stack.pop() / curNum; 
//                 }
//                 stack.push(curNum);
//             }else{
//                 operator = arr[i];
//             }
//         }
//         int total = 0;
//         while(!stack.isEmpty()){
//             total += stack.pop();
//         }
//         return total;
//     }
// }


class Solution {
    public int calculate(String s) {
        int res = 0, last = 0, num = 0;
        char op = '+';
        for(int i=0; i<s.length(); i++) {
            char c = s.charAt(i);
            if(c >= '0' && c <= '9') {
                num = num * 10 + (c - '0');
            }
            if((c < '0' || c > '9') && c != ' ' || i == s.length() - 1) {
                if(op == '+') {
                    res += last;
                    last = num;
                } else if(op == '-') {
                    res += last;
                    last = -num;
                } else if(op == '*') {
                    last *= num;
                } else if(op == '/') {
                    last /= num;
                }
                op = c;
                num = 0;
            }
        }
        return res + last;
    }
}