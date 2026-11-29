class Solution {
    public void sortColors(int[] nums) {
        int reds = 0;
        int blues = 0;
        for(int i:nums){
            if(i == 0){
                reds++;
            }
            else if(i == 2){
                blues++;
            }
        }

        for(int i = 0 ; i < nums.length; i++){
            if(i < reds){
                nums[i] = 0;
            }
            else if(i > nums.length-blues-1){
                nums[i] = 2;
            }
            else{
                nums[i] = 1;
            }
        }
        
    }
}