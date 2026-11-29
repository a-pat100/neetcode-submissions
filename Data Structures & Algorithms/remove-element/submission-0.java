class Solution {
    public int removeElement(int[] nums, int val) {
        int i = 0;
        int j = 0;
        while (j < nums.length){
            if(nums[j] != val){
                //exchange i,j //i++,j++
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;j++;
            }
            else {
                j++;
            }
        }
        return i;
        
    }
}