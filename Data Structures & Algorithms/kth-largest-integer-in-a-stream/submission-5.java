class KthLargest {
    int k;
    PriorityQueue<Integer> heap;

    public KthLargest(int k, int[] nums) {
        this.k = k;

        heap = new PriorityQueue<Integer>(k+1);

        for(int i:nums){
            add(i);
        }
    }
    
    public int add(int val) {
        if(heap.size() < k){
            heap.offer(val);
        }
        else if(heap.peek() < val){
            heap.offer(val);
            heap.poll();
        }
        return heap.peek();
    }
}
