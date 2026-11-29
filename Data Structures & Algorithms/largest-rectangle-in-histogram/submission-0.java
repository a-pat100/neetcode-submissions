class Solution {
    public int largestRectangleArea(int[] h) {
        int[] smallerToLeft = new int[h.length];
        int[] smallerToRight = new int[h.length];

        Stack<Integer> stack = new Stack<>();
        for (int i = h.length-1; i >= 0; i--) {

            while (!stack.isEmpty() && h[stack.peek()] >= h[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                smallerToRight[i] = h.length;
            }
            else {
                    smallerToRight[i] = stack.peek();
            }
            stack.push(i);
        }


        stack.clear();


        for (int i = 0; i < h.length; i++) {
            while (!stack.isEmpty() && h[stack.peek()] >= h[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                smallerToLeft[i] = -1;
            }
            else {
                smallerToLeft[i] = stack.peek();
            }
            stack.push(i);
        }
        
        int ans = 0;
        for (int i = 0; i < h.length; i++) {
            ans = Math.max(ans,h[i]*(smallerToRight[i]-smallerToLeft[i]-1));
        }
        
        return ans;

    }
}
