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
    public List<Integer> inorderTraversal(TreeNode root) {
        ans = new ArrayList<Integer>();
        navigate(root, ans);
        return ans;
    }

    public void navigate(TreeNode root, ArrayList<Integer> ans){
        if(root  == null) return;
        navigate(root.left, ans);
        this.ans.add(root.val);
        navigate(root.right, ans);
    }

}