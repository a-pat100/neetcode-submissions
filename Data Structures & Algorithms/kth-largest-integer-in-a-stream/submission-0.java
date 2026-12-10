class KthLargest {
    int k;
    PriorityQueue<Integer> heap;

    public KthLargest(int k, int[] nums) {
        this.k = k;

        heap = new PriorityQueue<Integer>();

        for(int i:nums){
            add(i);
        }
    }
    
    public int add(int val) {
        heap.offer(val);
        if(heap.size()>k) heap.poll();
        return heap.peek();
    }
}
