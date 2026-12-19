class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String str : strs){
            String key = generateKey(str);
            if(map.containsKey(key)){
                map.get(key).add(str);
            }else{
                List<String> list = new LinkedList();
                list.add(str);
                map.put(key, list);
            }
        }
        return new ArrayList<>(map.values());
    }
    private String generateKey(String str){
        int[] map = new int[26];
        char[] arr = str.toCharArray();
        for(char curChar : arr){
            map[curChar - 'a']++;
        }
        StringBuilder sb = new StringBuilder();
        for(int num : map){
            sb.append(num);
            sb.append("#");
        }
        return sb.toString();
    }
}