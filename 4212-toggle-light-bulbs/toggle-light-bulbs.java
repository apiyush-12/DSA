// class Solution {
//     public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
//         Set<Integer> set = new HashSet<>();
//         for(int bulb : bulbs){
//             if(set.contains(bulb)){
//                 set.remove(bulb);
//             }else{
//                 set.add(bulb);
//             }
//         }
//         List<Integer> ans = new ArrayList<>(set);
//         Collections.sort(ans);
//         return ans;
//     }
// }

// class Solution {
//     public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
//         List<Integer> list = new ArrayList<>();
//         boolean[] arr = new boolean[101];
//         for(int i=0; i<bulbs.size(); i++){
//             int b = bulbs.get(i);
//             arr[b] = !arr[b];
//         }
//         for(int i=0; i<=100; i++){
//             if(arr[i]) list.add(i);
//         }
//         return list;
//     }
// }

class Solution{
    public List<Integer> toggleLightBulbs(List<Integer> bulbs){
        List<Integer> list = new ArrayList<>();
        boolean[] check = new boolean[101];
        for(int i=0; i<bulbs.size(); i++){
            int b = bulbs.get(i);
            check[b] = !check[b];
        }
        for(int i=0; i<101; i++){
            if(check[i]) list.add(i);
        }
        return list;
    }
}