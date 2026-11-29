class Solution {
        public int trap(int[] h) {
            int i = 0;
            int j = h.length-1;
            int lMax = h[i];
            int rMax = h[j];
            int ans = 0;
            while(j > i){
                lMax = Math.max(lMax,h[i]);
                rMax = Math.max(rMax,h[j]);
                if(lMax <= rMax){
                    ans+=(lMax-h[i]);
                    i++;
                }
                else{
                    ans+=(rMax-h[j]);
                    j--;
                }
            }
            return ans;
        }
    }