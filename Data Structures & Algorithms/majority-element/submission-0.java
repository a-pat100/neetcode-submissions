class Solution {
    public int majorityElement(int[] nums) {
        int e = 0;
        int f = 0;
        for(int i : nums){
            if(i == e){
                f++;
            }
            if(i!=e){
                if(f == 0){
                    f = 1;
                    e = i;
                }
                else{
                    f--;
                }
            }
        }
        return e;
        
    }
}