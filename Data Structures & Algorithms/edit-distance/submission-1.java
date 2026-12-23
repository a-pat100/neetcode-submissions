class Solution {
    public int minDistance(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n+1][m+1];



        for(int i = 0 ; i <= n ; i++){
            for(int j = 0 ; j <= m ; j++){
                if(i == 0 || j == 0){
                    dp[i][j] = i+j; continue;
                }
                int u = dp[i-1][j];
                int l = dp[i][j-1];
                int d = dp[i-1][j-1];
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = Math.min(d,u < l ? u+1:l+1);
                }
                else{
                    dp[i][j] = Math.min(d+1,u < l ? u+1:l+1);
                }
            }
        }
        return dp[n][m];
    }
}
