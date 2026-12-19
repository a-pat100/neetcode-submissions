class Solution {
    public int maxProduct(int[] nums) {

        int ans = Integer.MIN_VALUE;
        
        
        int a = 1;
        int b = 1;

        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i] > 0){
                b*=nums[i];
                a*=nums[i];
            }
            else if(nums[i] < 0){
                int b_bkp = b;
                b=a*nums[i];
                a=b_bkp*nums[i];
                a = Math.max(a,b);
                b = 1;
            }
            else{
                ans = Math.max(ans,0);
                a = b = 1;
                continue;
            }
            
            ans = Math.max(ans,a);
        }

        return ans;
    }
}
