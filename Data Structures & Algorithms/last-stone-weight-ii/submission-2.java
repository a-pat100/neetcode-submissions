class Solution {
    int minTargetReached = Integer.MAX_VALUE;
    int[] stones;
    boolean[][] dp;
    public int lastStoneWeightII(int[] stones) {
        
        this.stones = stones;
        
        int sum = 0;
        
        for(int i:stones){
            sum+=i;
        }

        int target = sum/2;

        dp = new boolean[stones.length][target+1];
        compute(stones.length-1,target);

        return sum + 2*minTargetReached -2*target ;

    }

    void compute(int n,int target){
        if(target < 0) return;
        if(n < 0){
            minTargetReached = Math.min(minTargetReached,target);return;
        }

        if(dp[n][target]) return;
        compute(n-1,target);
        compute(n-1,target-stones[n]);
        dp[n][target] = true;
        
    }
}