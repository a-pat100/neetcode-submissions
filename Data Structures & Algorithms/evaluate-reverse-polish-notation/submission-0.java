class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> numbers = new Stack<>();
        //"+","-","*","/"
        for(String s:tokens){
            if("+-*/".contains(s)){
                int a = numbers.pop();
                int b = numbers.pop();
                if(s.equals("+")){
                    numbers.push(a+b);
                }
                if(s.equals("-")){
                    numbers.push(b-a);
                }
                if(s.equals("*")){
                    numbers.push(a*b);
                }
                if(s.equals("/")){
                    numbers.push(b/a);
                }
            }
            else {
                int i = Integer.parseInt(s);
                numbers.push(i);
            }
        }
        return numbers.peek();
    }
}
