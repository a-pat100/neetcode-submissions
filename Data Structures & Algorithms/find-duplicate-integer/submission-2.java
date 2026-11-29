class Solution {
    public int findDuplicate(int[] nums) {
        
        for(int i = 0 ; i < nums.length; i++){
            int modi = Math.abs(nums[i]);
            if(nums[modi] < 0) return modi;
            nums[modi] = -1*((nums[modi]));
        }
        return 0;

    }
}
