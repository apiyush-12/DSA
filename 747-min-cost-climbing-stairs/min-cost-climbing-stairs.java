class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int first = cost[0], sec = cost[1];
        int max = 0;
        for(int i=2; i<cost.length; i++){
            max = Math.min(first, sec) + cost[i];
            first = sec;
            sec = max;
        }
        return Math.min(first, sec);
    }
}