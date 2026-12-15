class Solution {
    int[] nums;
    int[] dp;
    int start;
    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];
        this.nums = nums;
        start = 1;
        dp = new int[nums.length+1];
        for(int i = 0 ; i < nums.length+1; i++){
            dp[i]  = -1;
        }
        dp[0] = 0;
        //run 1
        int case1 = calculate(nums.length-1);
        dp = new int[nums.length+1];
        for(int i = 0 ; i < nums.length+1; i++){
            dp[i]  = -1;
        }
        dp[0] = 0;
        dp[1] = 0;
        start = 2;
        //run 2
        int case2 = calculate(nums.length);

        return Math.max(case1,case2);
    }

    public int calculate(int end){
        if(end < start) return 0;
        if(dp[end] > -1) return dp[end];
        return dp[end] = Math.max(nums[end-1] + calculate(end-2),calculate(end-1));
    }
}
