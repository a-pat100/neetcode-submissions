class Solution {

    class Task{
        char taskId;
        int count;
        int order;
    }



    //(a,b)->(b.order == a.order)?(b.count-a.count):(a.order-b.order)

    public int leastInterval(char[] tasks, int n) {

            PriorityQueue<Task> readyTasks = new PriorityQueue<Task>((a,b)->(b.count-a.count));
            PriorityQueue<Task> coolingDownTasks = new PriorityQueue<Task>((a,b)->(a.order-b.order));

        int[] charCounts = new int[26];

        for(char c:tasks){
            charCounts[c-'A']++;
        }

        for(int i = 0; i < 26; i++){
            if(charCounts[i] == 0) continue;
            Task task = new Task();
            task.taskId = (char)('A' + i);
            task.count = charCounts[i];
            task.order = 0;
            readyTasks.offer(task);
        }

        int seq = 0; 
        while(!readyTasks.isEmpty() || !coolingDownTasks.isEmpty()){
            seq++;
            while(!coolingDownTasks.isEmpty() && coolingDownTasks.peek().order < seq){
                readyTasks.offer(coolingDownTasks.poll());
            }
            if(readyTasks.isEmpty()) continue;

            Task task = readyTasks.poll();
            if(task.count > 1){
                task.count--;
                task.order = seq + n;
                coolingDownTasks.offer(task);
            }
            
        }
        return seq;
    }
}
