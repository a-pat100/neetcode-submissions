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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        
        return check(root,targetSum,0);

    }

    public boolean check(TreeNode root, int targetSum, int currentSum) {
        if(root == null) return false;

        int newVal = currentSum + root.val;
        if(root.left == null && root.right == null) return (targetSum == newVal);
        return(check(root.left,targetSum,newVal) || check(root.right,targetSum,newVal) );
    }

}