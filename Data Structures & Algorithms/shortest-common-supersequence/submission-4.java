class Solution {
    public String shortestCommonSupersequence(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n+1][m+1];
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= m ; j++){
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }
                else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }

        int l = m+n-dp[n][m];

        int i = n;
        int j = m;
        char[] ansArr = new char[l];
        String ans = "";

        while(i > 0 || j > 0){
            if(j == 0){
                ansArr[--l] = s1.charAt(i-1);
                i--;continue;
            }
            else if(i == 0){
        
                ansArr[--l] = s2.charAt(j-1);
                j--; continue;
            }


            if(j > 0 && i > 0 && s1.charAt(i-1) == s2.charAt(j-1)){
                ansArr[--l] = s1.charAt(i-1);
                
                i--;j--;
            }
            else if(dp[i-1][j] > dp[i][j-1]){
                ansArr[--l] = s1.charAt(i-1);
                i--;
            }
            else{
                ansArr[--l] = s2.charAt(j-1);
                j--;
            }
        }
        return new String(ansArr);
    }
}