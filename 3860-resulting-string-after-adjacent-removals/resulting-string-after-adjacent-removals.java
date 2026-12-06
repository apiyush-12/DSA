// class Solution {
//     public String resultingString(String s) {
//         StringBuilder st = new StringBuilder();
//         for(char c : s.toCharArray()){
//             int len = st.length();
//             if(len > 0){
//                 char top = st.charAt(len-1);
//                 if(helper(top, c)){
//                     st.deleteCharAt(len-1);
//                     continue;
//                 }
//             }
//             st.append(c);
//         }
//         return st.toString();
//     }
//     private boolean helper(char a, char b){
//         int diff = Math.abs(a - b);
//         return diff == 1 || diff == 25;
//     }
// }



class Solution{
    public String resultingString(String s){
        StringBuilder st = new StringBuilder();
        for(char ch : s.toCharArray()){
            int len = st.length();
            if(len > 0){
                char top = st.charAt(len-1);
                if(helper(top, ch)){
                    st.deleteCharAt(len - 1);
                    continue;
                }
            }
            st.append(ch);
        }
        return st.toString();
    }
    private boolean helper(char a, char b){
        int diff = Math.abs(a-b);
        return diff == 1 || diff == 25;
    }

}