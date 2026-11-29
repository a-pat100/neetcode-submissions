class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int[] ans = new int[nums.length];
        int products = 1;

        for(int i = 0 ; i < nums.length; i++){
            ans[i] = products;
            products *= nums[i]; 
        }
        products = 1;
        for(int i = nums.length-1 ; i > -1; i--){
            ans[i] *= products;
            products *= nums[i];
        }

        return ans;


    }
}  
