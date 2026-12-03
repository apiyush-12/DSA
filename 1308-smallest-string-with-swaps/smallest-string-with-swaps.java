// class Solution {
//     public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
//         int n = s.length();
//         int[] parent = new int[n];
//         int[] size = new int[n];
//         for(int i=0; i<n; i++){
//             parent[i] = i;
//             size[i] = 1;
//         }
//         for(List<Integer> pair : pairs){
//             int u = pair.get(0);
//             int v = pair.get(1);
//             int pu = find(parent, u);
//             int pv = find(parent, v);

//             if(pu != pv){
//                 if(size[pu] < size[pv]){
//                     int temp = pu;
//                     pu = pv;
//                     pv = temp;
//                 }
//                 parent[pv] = pu;
//                 size[pu] += size[pv];
//             }
//         }
//         Map<Integer, PriorityQueue<Character>> map = new HashMap<>();
//         for(int i=0; i<n; i++){
//             int root = find(parent, i);
//             map.putIfAbsent(root, new PriorityQueue<>());
//             map.get(root).offer(s.charAt(i));
//         }
//         StringBuilder result = new StringBuilder();
//         for(int i=0; i<n; i++){
//             int root = find(parent, i);
//             result.append(map.get(root).poll());
//         }
//         return result.toString();
//     }
//     private int find(int[] parent, int x){
//         if(parent[x] != x){
//             parent[x] = find(parent, parent[x]);
//         }
//         return parent[x];
//     }
// }




class Solution{
    class Union{
        int[] par;
        int[] size;
        public Union (int n){
            par = new int[n];
            size = new int[n];
            for(int i=0; i<n; i++){
                par[i] = i;
                size[i] = 1;
            }
        }
        public void union(int a, int b){
            int pa = find(a);
            int pb = find(b);

            if(pa == pb) return;

            if(size[pa] >= size[pb]){
                par[pb] = pa;
                size[pa] += size[pb];
            }else{
                par[pa] = pb;
                size[pb] += size[pa];
            }
        }
        public int find(int u){
            if(par[u] == u) return u;
            return par[u] = find(par[u]);
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs){
        int n = s.length();
        Union un = new Union(n);

        for(List<Integer> p : pairs){
            un.union(p.get(0), p.get(1));
        }
        Map<Integer, List<Integer>> m = new HashMap<>();

        for(int i=0; i<n; i++){
            int p = un.find(i);
            m.computeIfAbsent(p, k -> new ArrayList<>()).add((int)s.charAt(i));
        }
        for(List<Integer> l : m.values()){
            Collections.sort(l);
        }
        char[] ch = new char[n];
        int[] idx = new int[n];
        for(int i=0; i<n; i++){
            int k = un.find(i);
            List<Integer> lt = m.get(k);

            ch[i] = (char)(int)lt.get(idx[k]);
            idx[k]++;
        }
        return new String(ch);
    }
}