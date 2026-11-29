class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> firstFound = new HashMap<Integer,Integer>();
        int k = 0;
        int[] ans = new int[2];
        for(int i:nums){
            if(!firstFound.containsKey(i)){
                firstFound.put(i,k);
            }
            k++;
        }
        int j = -1;
        int i = 0 ;
        for(i = 0 ; i < nums.length; i++){
            if(firstFound.containsKey(target-nums[i])){
                j = firstFound.get(target-nums[i]);
                if(j==i) continue;
                break;
            }
        }
        if(i < j){
            ans[0] = i;
            ans[1] = j;
        }
        else{
            ans[0] = j;
            ans[1] = i;
        }
        return ans;
    }
}
