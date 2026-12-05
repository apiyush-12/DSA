class Solution {
    public String minWindow(String s, String t) {
        int[] arr = new int[128];
        char[] s_arr = s.toCharArray();
        char[] t_arr = t.toCharArray();
        for(char cur : t_arr){
            arr[cur]++;
        }
        int L = 0, R = 0;
        int min = Integer.MAX_VALUE;
        String ans = "";
        int counter = 0;

        while(R < s_arr.length){
            char curChar = s_arr[R];
            if(arr[curChar]-- > 0){
                counter++;
            }
            while(counter == t_arr.length){
                int currWindow = R - L + 1;
                if(currWindow < min){
                    min = currWindow;
                    ans = s.substring(L, R+1);
                }
                char leftChar = s_arr[L];
                if(arr[leftChar]++ >= 0){
                    counter--;
                }
                L++;
            }
            R++;
        }
        return ans;
    }
}