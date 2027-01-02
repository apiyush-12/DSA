class Solution {
    public int secondHighest(String s) {
        int f = -1, sS = -1;
        for(int c : s.toCharArray()){
            if(Character.isDigit(c)){
                int num = c - '0';
                if(num > f){
                    sS = f;
                    f = num;
                }else if(num < f && num > sS){
                    sS = num;
                }
            }
        }
        return sS;
    }
}