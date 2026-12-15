class Solution {
    public boolean isHappy(int n) {


        Set<Integer> lookup = new HashSet<Integer>();


        while(!lookup.contains(n) && n!=1){
            lookup.add(n);
            n = sosq(n);
        }

        if (n == 1) return true;
        else return false;
        
    }



    public int sosq(int n){

        int sumOfSqOfDigits  = 0;
        while(n > 0){
            int digit = n%10;
            sumOfSqOfDigits += digit*digit;
            n = n/10;
        }

        return sumOfSqOfDigits;

    }


}
