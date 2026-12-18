class Solution {
    char[] arr1;
    char[] arr2;
    int[][] dp;
    public int longestCommonSubsequence(String text1, String text2) {
            int m = text1.length();
            int n = text2.length();
            arr1 = text1.toCharArray();
            arr2 = text2.toCharArray();
            dp = new int[m][n];
            for(int[] arr:dp ){
                for(int i = 0 ; i < arr.length ; i++){
                    arr[i] = -1;
                }
            }
            return lcs(m-1,n-1);

    }

    public int lcs(int m, int n){
        if(m < 0 || n < 0){
            return 0;
        }
        if(dp[m][n] > -1) return dp[m][n];

        if(arr1[m] == arr2[n]){
            return dp[m][n] =  1 + lcs(m-1,n-1);
        }
        return dp[m][n] =  Math.max(lcs(m-1,n),lcs(m,n-1));
    }
}
