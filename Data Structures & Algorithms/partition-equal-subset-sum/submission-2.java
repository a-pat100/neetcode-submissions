class Solution {
    int target;
    int[] nums;
    int[][] dp;
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int i:nums){
            sum+=i;
        }
        if(sum%2==1) return false;
        target = sum/2;
        this.nums = nums;
        this.dp = new int[nums.length][target+1];
        for(int[] arr:dp){
            for(int i = 0 ; i  < arr.length; i++){
                arr[i] = -1;
            }
        }
        return canTarget(target,nums.length-1);
    }

    public boolean canTarget(int target, int n){
        if(target == 0) return true;
        if(n < 0 || target < 0) return false;
        if(dp[n][target]!= -1) return (dp[n][target]== 1);
        canTarget(target,n-1);
        canTarget(target-nums[n],n-1);
        //else return();
        dp[n][target] = (canTarget(target,n-1) || canTarget(target-nums[n],n-1))?1:0;
        return (dp[n][target] == 1);
    }
}
