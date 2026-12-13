class Solution {
    //minCostClimbingStairs
    int[] costs;
    public int minCostClimbingStairs(int[] cost) {
        costs = new int[cost.length+1];
        
        costs[0] = 0;
        costs[1] = 0;

        int k = 2;
        while(k <= cost.length){
            costs[k] = Math.min(cost[k-1]+costs[k-1],cost[k-2]+costs[k-2]);k++;
        }
        return costs[cost.length];

    }


}
