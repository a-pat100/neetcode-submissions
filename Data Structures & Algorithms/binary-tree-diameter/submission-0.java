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
    int maxDiameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        
        depth(root);
        return this.maxDiameter;

    }

    public int depth(TreeNode root){
        if(root == null) return 0;
        int leftDepth = depth(root.left);
        int rightDepth = depth(root.right);
        int depth = Math.max(leftDepth, rightDepth) + 1;
        this.maxDiameter = Math.max(this.maxDiameter,leftDepth + rightDepth);
        return depth;
    }



}
