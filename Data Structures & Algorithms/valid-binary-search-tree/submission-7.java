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

        ArrayList<Integer> arr = new ArrayList<Integer>();

        navigate(root,arr);

        for( int i = 0 ; i < arr.size()-1; i++){
            if(arr.get(i) >= arr.get(i+1)){
                return false;
            }
        }
        return true;


    }

    public void navigate(TreeNode node,ArrayList<Integer> arr){
        if(node == null) return;

        navigate(node.left,arr);
        arr.add(node.val);
        navigate(node.right,arr);

    }


}
