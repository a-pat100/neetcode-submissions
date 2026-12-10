class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> queue = new PriorityQueue<Integer>((a,b)-> b-a);
        for(int i:stones) queue.offer(i);
        while(queue.size() > 1){
            int a = queue.poll();
            int b = queue.poll();
            if(a == b) continue;
            else queue.offer(Math.abs(a-b));
        }
        if(queue.size() == 0) return 0;
        return queue.peek();
    }
}
