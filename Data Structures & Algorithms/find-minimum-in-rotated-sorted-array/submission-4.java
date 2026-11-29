class Solution {
    public int findMin(int[] nums) {
    return  nums[find(nums,0,nums.length-1)];
        
    }

    public int find(int[] nums,int start,int end){
        if(nums.length == 1 || start == end) return 0; 
        
        int mid = (start+end)/2;
        if(nums[mid] > nums[mid+1]){
            return mid+1;
        }
        
        if(nums[mid] <= nums[end]){
            return find(nums,start,mid);
        }
        else{
            return find(nums,mid+1,end);
        }
    }
}
