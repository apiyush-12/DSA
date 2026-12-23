class Solution{
    public int minDeletion(String s, int k){
        int n = s.length();
        int[] freq = new int[26];
        for(char c : s.toCharArray()){
            freq[c-'a']++;
        }
        Arrays.sort(freq);
        int total = 0;
        for(int i=25; i>=0; i--){
            if(k == 0) break;
            if(freq[i] != 0){
                total += freq[i];
                k--;
            }
        }
        return n - total;
    }
}