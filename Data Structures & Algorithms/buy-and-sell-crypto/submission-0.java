class Solution {
    public int maxProfit(int[] prices) {
            int minYet = 10000;
            int ans = 0;
            for(int i:prices){
                if(i < minYet){
                    minYet = i;
                }
                else {
                    ans = Math.max(ans,i-minYet);
                }
            }
            return ans;
        }
}
