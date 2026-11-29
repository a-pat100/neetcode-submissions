class Solution {
    public int search(int[] nums, int target) {
        return search(nums,0,nums.length-1,target);
    }

    public int search(int[] nums,int start, int end,  int target) {
        
        
        int mid = (start+end)/2;
        if(nums[mid] == target) return mid;
        if(end <= start) return -1;
        if(nums[mid] < target){
            return search(nums,mid+1,end,target);
        }
        else{
            return search(nums,start,mid,target);
        }


    }

}

