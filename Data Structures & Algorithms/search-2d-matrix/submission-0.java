class Solution {

    int[][] matrix;
    int m ;
    int n ;

    public boolean searchMatrix(int[][] nums, int target) {
        this.matrix = nums;
        this.m = matrix.length;
        this.n = matrix[0].length;
        return search(nums,0,n*m-1,target) > -1;
    }

    

    public int search(int[][] nums,int start, int end,  int target) {
        
        int mid = (start+end)/2;
        if(get(mid) == target) return mid;
        if(end <= start) return -1;
        if(get(mid) < target){
            return search(nums,mid+1,end,target);
        }
        else{
            return search(nums,start,mid,target);
        }
    }

    public int get(int i){
        
        int x = i%n;
        int y = i/n;
        return matrix[y][x];
    }
    

}



