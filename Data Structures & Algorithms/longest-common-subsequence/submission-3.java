class Solution {
    char[] arr1;
    char[] arr2;
    int[][] dp;
    public int longestCommonSubsequence(String text1, String text2) {
            int m = text1.length();
            int n = text2.length();
            arr1 = text1.toCharArray();
            arr2 = text2.toCharArray();
            dp = new int[m+1][n+1];
            for(int j = 1 ; j <= m  ; j++){
                for(int i = 1 ; i <= n ; i++){
                    if(arr1[j-1] == arr2[i-1]){
                        dp[j][i] = 1 + dp[j-1][i-1];
                    }
                    else{
                        dp[j][i] = Math.max(dp[j-1][i],dp[j][i-1]);
                    }
                }
            }
            return dp[m][n];

    }

}
