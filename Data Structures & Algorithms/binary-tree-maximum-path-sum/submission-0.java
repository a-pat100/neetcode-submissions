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

    int ans = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        maxSum(root);
        return ans;
        
    }

    public int maxSum(TreeNode root){
        if(root == null) return 0;
        int leftSum = Math.max(maxSum(root.left),0);
        
        int rightSum = Math.max(maxSum(root.right),0);

        ans = Math.max(ans,leftSum+rightSum+root.val);
        return Math.max(leftSum+root.val,rightSum+root.val);
    }


}
