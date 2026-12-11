// class Solution {
//     public int[] arrayChange(int[] nums, int[][] operations) {
//         int n = nums.length;
//         Map<Integer, Integer> map = new HashMap<>();
//         for(int i=0; i<n; i++){
//             map.put(nums[i], i);
//         }
//         for(int[] op : operations){
//             int oldV = op[0];
//             int newV = op[1];
//             int idx = map.get(oldV);
//             nums[idx] = newV;
//             map.remove(oldV);
//             map.put(newV, idx);
//         }
//         return nums;
//     }
// }


// class Solution{
//     public int[] arrayChange(int[] nums, int[][] operations){
//         int n = nums.length;
//         Map<Integer, Integer> map = new HashMap<>();
//         for(int i=0; i<n; i++) map.put(nums[i], i);
//         for(int[] op : operations){
//             int i = map.get(op[0]);
//             nums[i] = op[1];
//             map.remove(op[0]);
//             map.put(op[1], i);
//         }
//         return nums;
//     }
// }


class Solution{
    public int[] arrayChange(int[] nums, int[][] operations){
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++) map.put(nums[i], i);
        for(int[] op : operations){
            int i = map.get(op[0]);
            nums[i] = op[1];
            map.put(nums[i], i);
        }
        return nums;
    }
}