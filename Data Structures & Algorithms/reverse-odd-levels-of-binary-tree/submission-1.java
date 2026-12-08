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
    public TreeNode reverseOddLevels(TreeNode root) {
        if(root == null) return null;
        int level = 0;

        Queue<TreeNode> queue = new ArrayDeque<TreeNode>();
        queue.offer(root);
        Deque<Integer> lastLevelValues = new ArrayDeque<Integer>();
        
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i = 0 ; i < size; i++){
                
                TreeNode node = queue.poll();
                if(level%2 == 1){
                    node.val = lastLevelValues.pop();
                }
                if(node.left != null){
                    queue.offer(node.left);
                    if(level%2 == 0){
                    lastLevelValues.push(node.left.val);
                    }
                }
                if(node.right != null){
                    queue.offer(node.right);
                    if(level%2 == 0){
                        lastLevelValues.push(node.right.val);
                    }
                }
            }
            ++level;
        }
        return root;
        
    }
}
