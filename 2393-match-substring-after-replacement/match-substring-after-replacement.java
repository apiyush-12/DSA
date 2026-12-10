// class Solution {
//     public boolean matchReplacement(String s, String sub, char[][] mappings) {
//         boolean[][] map = new boolean[128][128];
//         for(char[] m : mappings){
//             map[m[0]][m[1]] = true;
//         }
//         int n = s.length();
//         int m = sub.length();
//         for(int i=0; i<=n-m; i++){
//             boolean match = true;
//             for(int j=0; j<m; j++){
//                 char a = sub.charAt(j);
//                 char b = s.charAt(i+j);
//                 if(a !=b && !map[a][b]){
//                     match = false;
//                     break;
//                 }
//             }
//             if(match){
//                 return true;
//             }
//         }
//         return false;
//     }
// }




class Solution{
    public boolean matchReplacement(String s, String sub, char[][] mappings){
        int n = s.length();
        int m = sub.length();
        if(m > n){
            return false;
        }
        boolean[][] canMap = new boolean[128][128];
        for(char[] pair : mappings){
            canMap[pair[0]][pair[1]] = true;
        }
        for(int i=0; i<= n - m; i++){
            boolean matched = true;
            for(int j=0; j<m; j++){
                char from = s.charAt(i+j);
                char to = sub.charAt(j);
                if(from != to && !canMap[to][from]){
                    matched = false;
                    break;
                }
            }
            if(matched) return true;
        }
        return false;
    }
}