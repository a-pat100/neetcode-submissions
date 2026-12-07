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

        ArrayList<Integer> ans;

    public List<Integer> preorderTraversal(TreeNode root) {
        
        ans = new ArrayList<Integer>();
        navigate(root);
        return ans;

    }

    public void navigate(TreeNode root){
        if(root  == null) return;
        this.ans.add(root.val);
        if(root.left != null) navigate(root.left);
        if(root.right != null) navigate(root.right);

    }

}