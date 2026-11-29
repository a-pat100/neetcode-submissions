class Solution {
    public int[] dailyTemperatures(int[] t) {
        //number of days after ith day after which a warmer temperature will appear
        //greater to the right approach

        Stack<Pair> stack = new Stack<>();
        int[] result = new int[t.length];
        for (int i = t.length-1; i >= 0 ; i--) {
            while(!stack.isEmpty() && stack.peek().n <= t[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                result[i] = 0;
            }
            else{
                if(stack.peek().n >= t[i]){
                    result[i] = stack.peek().i - i;
                }
            }
            stack.push(new Pair(t[i],i));
        }
        return result;


    }

    class Pair{
        int n;
        int i;
        public Pair(int n, int i){
            this.n = n;
            this.i = i;
        }

    }
}
