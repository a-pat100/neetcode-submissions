class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> queue = new PriorityQueue<Integer>();

        for(int i:nums){
            if(queue.size() == k){
                if(queue.peek() > i){
                    continue;
                }
            }
            queue.offer(i);
            if(queue.size() > k){
                queue.poll();
            }
        }

        return queue.peek();
        
    }
}
