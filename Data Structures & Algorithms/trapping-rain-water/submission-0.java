class Solution {
        public int trap(int[] h) {
            //right max's
            int[] rightMax = new int[h.length];
            rightMax[h.length-1] = h[h.length-1];
            for(int i = h.length-2; i >= 0; i--){
                rightMax[i] = Math.max(rightMax[i+1],h[i]);
            }
            //left max's
            int[] leftMax = new int[h.length];
            leftMax[0] = h[0];
            for(int i = 1; i < h.length; i++){
                leftMax[i] = Math.max(leftMax[i-1],h[i]);
            }

            //water level final && sum
            int ans = 0;
            for(int i = 1; i < h.length; i++){
                ans += Math.min(leftMax[i],rightMax[i]) - h[i];
            }
            return ans;
        }
    }