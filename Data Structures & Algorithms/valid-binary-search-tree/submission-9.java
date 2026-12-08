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
    int lastAddedVal = -1000000001;
    boolean ans = true;

    public boolean isValidBST(TreeNode root) {
        if(root == null) return true;

        ArrayList<Integer> arr = new ArrayList<Integer>();

        navigate(root);


        return ans;


    }

    public void navigate(TreeNode node){
        if(!ans) return;
        if(node == null) return;

        navigate(node.left);
        //arr.add(node.val);
        if(lastAddedVal >= node.val) ans = false;
        lastAddedVal = node.val;
        navigate(node.right);

    }


}
