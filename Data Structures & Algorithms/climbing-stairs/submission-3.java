class Solution {

    
    public int climbStairs(int n) {
        int arr[] = new int[n+1];
        arr[0] = 1;
        arr[1] = 1;
        if(n < 2) return arr[n];
        int k = 2;
        while(k <= n){
            arr[k] = arr[k-1] + arr[k-2]; k++;
        }
        return arr[n];
    }



}
