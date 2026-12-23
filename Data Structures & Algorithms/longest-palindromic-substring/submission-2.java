class Solution {
    public String longestPalindrome(String s) {
        if(s == null) return "";
        int l = s.length();
        if(l == 0 || l == 1) return s;
        int[][] dp = new int[l+1][l+1];
        int maxYet = 1;
        int start = 0;
        int end = 1;
        for(int i = 1; i <= l; i++){
            for(int j = 1; j <= l ; j++){
                if(s.charAt(i-1)==s.charAt(l-j)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }
                if(dp[i][j] > maxYet){
                    if(l-j == i-dp[i][j]){
                        maxYet = dp[i][j];
                        end = i-1;
                    }
                }
            }
        }
        //return maxYet + "";
        return s.substring(end+1-maxYet,end+1);
    }
}
