class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int min = 1;
        int max = 1000000000;
        return search(piles,min, max,h);
        
    }

    public int search(int[] nums,int start, int end,  int target) {
        
        if(start == end) return start;
        int mid = (start+end)/2;
        
        if(tet(nums,mid) <= target){
            return (search(nums,start,mid,target));
        }
        else{
            return search(nums,mid+1,end,target);
        }
    }

    public int tet(int[] piles,int k){
        int i = 0;
        for(int j : piles){
            i+=j/k;
            if(j%k > 0) i++;
        }
        return i;
    }
}
