class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int i:nums){
            sum+=i;
        }
        if(sum%2==1) return false;
        int target = sum/2;
        boolean[][] dp = new boolean[nums.length+1][target+1];
        for( int i = 0 ; i < nums.length+1; i++){
            for(int j = 0; j < target+1;j++){
                if(j==0){
                    dp[i][j] = true;;
                    continue;
                }
                if(i==0){
                    dp[i][j] = false;
                    continue;
                }
                if(j - nums[i-1] < 0) {dp[i][j] = dp[i-1][j]; continue;}
                dp[i][j] = dp[i-1][j] || dp[i-1][j - nums[i-1]];
                //if(j == target && dp[i][j]) return true;
            }
        }
        return dp[nums.length][target];
    }
}
