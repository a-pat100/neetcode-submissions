class Solution {
    public int numSquares(int n) {
        int s = (int)Math.pow(n,0.5);
        int[][] dp = new int[s+1][n+1];

        for(int j = 1 ; j <=n; j++ ){
            dp[0][j] = -1;
        }
        for(int j = 0 ; j <=s; j++ ){
            dp[j][0] = 0;
        }

        for(int i = 1 ; i <= s ; i++){
            for(int j = 1 ; j <=n; j++ ){
                if(j - i*i < 0){
                    dp[i][j] = dp[i-1][j]; continue;
                }
                // if(dp[i-1][j] < 0 || dp[i][j - i*i] < 0){
                //     dp[i][j] = Math.max(dp[i-1][j],1+dp[i][j - i*i]);
                // }

                if(dp[i][j - i*i] < 0){
                    dp[i][j] = dp[i-1][j];
                }
                else if(dp[i-1][j] < 0){
                    dp[i][j] =  1+dp[i][j - i*i];
                }
                else{
                    dp[i][j] = Math.min(dp[i-1][j],1+dp[i][j - i*i]);
                }
            }
        }
        return dp[s][n];
    }
}