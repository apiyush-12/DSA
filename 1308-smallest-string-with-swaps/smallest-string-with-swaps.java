class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];
        int[] size = new int[n];
        for(int i=0; i<n; i++){
            parent[i] = i;
            size[i] = 1;
        }
        for(List<Integer> pair : pairs){
            int u = pair.get(0);
            int v = pair.get(1);
            int pu = find(parent, u);
            int pv = find(parent, v);

            if(pu != pv){
                if(size[pu] < size[pv]){
                    int temp = pu;
                    pu = pv;
                    pv = temp;
                }
                parent[pv] = pu;
                size[pu] += size[pv];
            }
        }
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();
        for(int i=0; i<n; i++){
            int root = find(parent, i);
            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }
        StringBuilder result = new StringBuilder();
        for(int i=0; i<n; i++){
            int root = find(parent, i);
            result.append(map.get(root).poll());
        }
        return result.toString();
    }
    private int find(int[] parent, int x){
        if(parent[x] != x){
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}