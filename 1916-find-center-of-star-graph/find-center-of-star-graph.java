class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            map.put(u, map.getOrDefault(u, 0)+1);
            map.put(v, map.getOrDefault(v, 0)+1);
        }
        Integer k = null;
        int hCount = Integer.MIN_VALUE;
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue() > hCount){
                hCount = entry.getValue();
                k = entry.getKey();
            }
        }
        return k;
    }
}