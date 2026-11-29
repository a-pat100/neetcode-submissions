class Solution {
    public int findDuplicate(int[] nums) {
        
        for(int i = 0 ; i < nums.length; i++){
            int k = nums[i];
            int modi = Math.abs(k);
            if(nums[modi] < 0) return modi;
            nums[modi] = -1*(Math.abs(nums[modi]));
        }
        return 0;

    }
}
