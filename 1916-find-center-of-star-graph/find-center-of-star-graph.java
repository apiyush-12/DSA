// class Solution {
//     public int findCenter(int[][] edges) {
//         int n = edges.length;
//         Map<Integer, Integer> map = new HashMap<>();
//         for(int i=0; i<n; i++){
//             int u = edges[i][0];
//             int v = edges[i][1];
//             map.put(u, map.getOrDefault(u, 0)+1);
//             map.put(v, map.getOrDefault(v, 0)+1);
//         }
//         Integer k = null;
//         int hCount = Integer.MIN_VALUE;
//         for(Map.Entry<Integer, Integer> entry : map.entrySet()){
//             if(entry.getValue() > hCount){
//                 hCount = entry.getValue();
//                 k = entry.getKey();
//             }
//         }
//         return k;
//     }
// }



class Solution{
    public int findCenter(int[][] edges){
        int u1 = edges[0][0];
        int v1 = edges[0][1];

        int u2 = edges[1][0];
        int v2 = edges[1][1];

        if(u1 == u2 || u1 == v2){
            return u1;
        }else{
            return v1;
        }
    }
}