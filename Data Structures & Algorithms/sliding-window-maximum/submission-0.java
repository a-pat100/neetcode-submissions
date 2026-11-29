class Solution {
     public int[] maxSlidingWindow(int[] nums, int k) {
        int[] ans = new int[nums.length - k + 1];
        int j = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < k; i++) {
            insert(queue,nums[i]);
        }
        ans[j++] = queue.getFirst();
        for (int i = k; i < nums.length; i++) {
            if(queue.getFirst() == nums[j-1]){
                queue.removeFirst();
            }
            insert(queue,nums[i]);
            ans[j++] = queue.getFirst();
        }
        return ans;
    }

    private void insert(Deque<Integer> queue, int num) {
        while (!queue.isEmpty() && queue.getLast() < num){
            queue.removeLast();
        }
        queue.addLast(num);
    }
}
