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
    public int goodNodes(TreeNode root) {

        return gn(root,-1000,0);
        
    }

    public int gn(TreeNode root, int maxYet, int count){
        if(root == null) return count;
        if(root.val >= maxYet){
            count++;
            maxYet = root.val;
        }
        count = gn(root.left,maxYet,count);
        count = gn(root.right,maxYet,count);
        return count;


    }
}
