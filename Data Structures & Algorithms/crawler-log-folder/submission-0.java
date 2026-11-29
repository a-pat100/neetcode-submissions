class Solution {
     public int minOperations(String[] logs) {
        Stack<String> stack = new Stack<>();
        for (String s:logs){
            if(s.equals("../")&& !stack.isEmpty()){
                stack.pop();
            } else if (s.contains("/") && !s.contains("./")) {
                stack.push(s.substring(0,s.length()-1));
            }
        }
        //System.out.println(stack.size());
        return stack.size();
    }
}