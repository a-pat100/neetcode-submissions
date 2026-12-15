class Solution {
    int[] nums;
    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];
        this.nums = nums;
        return Math.max(calculate(0,nums.length-2),calculate(1,nums.length-1));
    }

    public int calculate(int start, int end){
        int[] dp = new int[nums.length +1];
        for(int i  = 0 ; i <= start; i++ ){
            dp[i] = 0;
        }
        dp[start + 1] = nums[start];
        for(int i = start+2; i <= end +1 ; i++){
            dp[i] =  Math.max(dp[i-1],dp[i-2] + nums[i-1]);
        }
        return dp[end +1];
    }
}