class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        for(String ch : arr){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        int pos = 0;
        for(String s : arr){
            if(map.get(s) == 1){
                pos++;
                if(k == pos) return s;
            }
        }
        return "";
    }
}