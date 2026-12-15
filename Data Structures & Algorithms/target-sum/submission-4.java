class Solution {

    int[] nums;
    int[][] dp;
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        this.nums = nums;

        for(int i:nums){
            total+=i;
        }
        if(total-target < 0) return 0;
        if((total-target)%2 == 1) return 0;
        int aim = (total-target)/2;
        dp = new int[nums.length][aim+1];
        for(int[] arr:dp){
            for(int i = 0 ; i  < arr.length;i++){
                arr[i] = -1;
            }
        }
        return calculate(nums.length-1,aim);

        
    }

    int calculate(int n, int target){
        if(target == 0 && n<0) return 1;
        if(target < 0 || n < 0) return 0;
        if(dp[n][target] > -1) return dp[n][target];
        int ans = calculate(n-1,target) + calculate(n-1,target-nums[n]);
        dp[n][target] = ans;
        return ans;
    }
}
