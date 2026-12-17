class Solution {
    int[] coins;
    int[][] dp;
    public int coinChange(int[] coins, int amount) {
        this.coins = coins;
        dp = new int[coins.length+1][amount+1];
        

        //no coins  - no amount can be built 
        for(int i = 1 ; i <= amount; i++ ){
            dp[0][i] = -1;
        }
        //0 amount can always be built with 0 number of coins

        //calculate for all range
        for(int i = 1 ; i <= coins.length ; i++){
            for(int j = 1; j <= amount; j++){
                int selected  = -1;
                if(j-coins[i-1] >= 0 && dp[i][j-coins[i-1]] > -1){
                    selected = 1+dp[i][j-coins[i-1]];
                }
                int notSelected = dp[i-1][j];
                if(selected > -1 && notSelected > -1){
                    dp[i][j] = Math.min(selected,notSelected);continue;
                }
                else{
                    dp[i][j] = Math.max(selected,notSelected);
                }
                
            }
        }
        return dp[coins.length][amount];
    }

    public int calculate(int n, int amount){
        if(amount == 0) return 0;
        if(amount < 0 || n < 0) return -1;
        if(dp[n][amount] > 0) return dp[n][amount];
        int selected = calculate(n,amount-coins[n]);
        int notSelected = calculate(n-1,amount);
        if (selected < 0) return dp[n][amount] = notSelected;
        if (notSelected < 0) return dp[n][amount] = selected + 1;
        return dp[n][amount] = Math.min(1 + selected, notSelected);

    }
}
