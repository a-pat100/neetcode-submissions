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
    public boolean isValidBST(TreeNode root) {
        if(root == null) return true;
        return isValidBST(root,root);
    }

    public boolean isValidBST(TreeNode root, TreeNode node) {
        if(node == null) return true;
        if(search(root,node.val) != node){
            return false;
        }
        if( node.left != null && node.left.val > node.val){
            return false;
        }
        if( node.right != null && node.right.val < node.val){
            return false;
        }

        return(isValidBST(root,node.left) && isValidBST(root,node.right));

        
    }



    public TreeNode search(TreeNode root,int val){
        if(root == null) return null;
        if(val < root.val){
            return search(root.left,val);
        }
        else if(val > root.val){
            return search(root.right,val);
        }
        else return root;
    }
}
