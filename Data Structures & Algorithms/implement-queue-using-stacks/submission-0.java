class MyQueue {
        
        Stack<Integer> mainStack;
        Stack<Integer> suppStack;

        public MyQueue() {
            mainStack = new Stack<>();
            suppStack = new Stack<>();
        }

        public void push(int x) {  
            mainStack.add(x);
        }
        

        public int pop() {
            while(mainStack.size()!=1){
                suppStack.push(mainStack.pop());
            }
            int x = mainStack.pop();
            while(!suppStack.isEmpty()){
                mainStack.push(suppStack.pop());
            }
            return x;
        }

        public int peek() {
            while(mainStack.size()!=1){
                suppStack.push(mainStack.pop());
            }
            int x = mainStack.pop();
            suppStack.push(x);
            while(!suppStack.isEmpty()){
                mainStack.push(suppStack.pop());
            }
            return x;
        }

        public boolean empty() {
            return mainStack.isEmpty();
        }
    }

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */