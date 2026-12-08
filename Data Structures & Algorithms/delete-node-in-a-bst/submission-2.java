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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return null;
        
        if(key > root.val){
            root.right =  deleteNode(root.right,key);
        }
        else if(key < root.val){
            root.left =  deleteNode(root.left,key);
        }else{
            //if left is null
                if(root.left == null) return root.right;
            //if rioght is null
                if(root.right == null) return root.left;
            //both not null then
                
                //find replacement 
                TreeNode replacementNode = root.right;
                while(replacementNode.left != null){
                    replacementNode = replacementNode.left;
                }
                root.val = replacementNode.val;
                //recurse
                root.right = deleteNode(root.right,replacementNode.val);
        }
        return root;
    }
}