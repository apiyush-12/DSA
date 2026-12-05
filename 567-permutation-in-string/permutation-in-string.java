class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] arr = new int[128];
        int L = 0, R = 0;
        char[] s1_arr = s1.toCharArray();
        char[] s2_arr = s2.toCharArray();
        for(char ch : s1_arr){
            arr[ch]++;
        }
        int minLen = Integer.MAX_VALUE;
        int counter = 0;
        while(R < s2.length()){
            char cur = s2_arr[R];
            if(arr[cur]-- > 0){
                counter++;
            }
            while(counter == s1.length()){
                minLen = Math.min(minLen, R - L + 1);
                char LeftChar = s2_arr[L];
                if(arr[LeftChar]++ >= 0){
                    counter--;
                }
                L++;
            }
            R++;
        }
        return minLen == s1.length();
    }
}