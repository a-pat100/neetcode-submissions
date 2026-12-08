/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public long kthLargestLevelSum(TreeNode root, int k) {


        PriorityQueue<Long> sums = new PriorityQueue<Long>();

        Queue<TreeNode> queue = new ArrayDeque<TreeNode>();
        if(root == null) return -1;
        queue.add(root);
        
        while(!queue.isEmpty()){
            int size = queue.size();
            long thisLevelSum = 0;
            for(int i = 0 ; i <  size; i++){
                TreeNode node = queue.poll();
                thisLevelSum += node.val;
                if(node.left!=null) queue.offer(node.left);
                if(node.right!=null) queue.offer(node.right);
            }

            sums.offer(thisLevelSum);
            if(sums.size() > k){
                sums.poll();
            }

        }
        if(sums.size()-k < 0) return -1;
        return sums.peek();
    }
}
