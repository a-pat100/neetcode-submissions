class Solution {
    public int[] twoSum(int[] num, int target) {
        int i = 0 ; 
        int j = num.length-1;
        while(j > i){
            if(num[i]+num[j] > target){ j--;}
            else if(num[i]+num[j] < target) {i++;}
            else{
                break;
            }
        }
        return new int[]{i+1,j+1};
    }
}
