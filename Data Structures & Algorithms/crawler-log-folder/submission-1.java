class Solution {
     public int minOperations(String[] logs) {
        Stack<String> stack = new Stack<>();
        int ans = 0;
        for (String s:logs){
            if(s.equals("../")&& ans!=0){
                ans--;
            } else if (s.contains("/") && !s.contains("./")) {
                ans++;
            }
        }
        //System.out.println(stack.size());
        return ans;
    }
}