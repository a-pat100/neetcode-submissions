class Solution {
    public boolean isValid(String s) {
            //'(', ')', '{', '}', '[' and ']'
            char[] cs = s.toCharArray();
            Stack<Character> stack = new Stack<>();
            for(char c:cs){
                if(c == '(' || c == '{' || c == '['){
                    stack.push(c);
                }
                else {
                    if(stack.isEmpty()){
                        return false;
                    }
                    if(c == ')' && stack.pop() != '('){
                        return false;
                    }
                    if(c == '}' && stack.pop() != '{'){
                        return false;
                    }
                    if(c == ']' && stack.pop() != '['){
                        return false;
                    }
                }
            }
            return stack.isEmpty();

        }
}
