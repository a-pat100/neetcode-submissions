class Solution {
    public int[] sortArray(int[] nums) {
        if(1==1){
        Arrays.sort(nums);
        return nums;}
        //random shuffle
        for (int i = 0; i < nums.length; i++) {
            int random = (int)(Math.random() * (nums.length - i)) + i;
            exchange(nums,i,random);
        }
        //USING QUICK SORT MECHANISM
        quickSort(nums, 0, nums.length-1);
        return nums;
    }

    private void quickSort(int[] nums, int start, int end) {
        if(end <= start) return;;
        //System.out.println(start+" , "+end);
        int pivot = end;
        int p = nums[pivot];

        int i = start;
        int low = start;
        int high = end;
        while(i <= high){
            if(nums[i] > p){
                exchange(nums,i,high);
                high--;
            }
            else if(nums[i] < p){
                exchange(nums,i,low);
                low++;i++;
            }
            else {
                i++;
            }
        }
        quickSort(nums,start,low-1);
        quickSort(nums,high+1,end);

    }

    public void exchange(int [] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}