class Solution {
    public int calPoints(String[] operations) {
        //Baseball Game
        //An integer x: Record a new score of x.
        //
        //'+': Record a new score that is the sum of the previous two scores.
        //
        //'D': Record a new score that is the double of the previous score.
        //
        //'C': Invalidate the previous score, removing it from the record.

        Stack<Integer> stack = new Stack<>();

        for(String s:operations){
            if(s.equals("+")){
                int a = stack.pop();
                int b = stack.pop();
                stack.push(b);
                stack.push(a);
                stack.push(a+b);
            } else if (s.equals("D")) {
                int a = stack.peek();
                stack.push(a+a);
            } else if (s.equals("C")) {
                stack.pop();
            }else {
                int a = Integer.parseInt(s);
                stack.push(a);
            }
        }
        int ans = 0;
        while (!stack.isEmpty()){
            ans+=stack.pop();
        }
        return  ans;
    }
}