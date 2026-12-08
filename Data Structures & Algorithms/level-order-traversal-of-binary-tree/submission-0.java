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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<List<Integer>>();
        if(root == null) return ans;
        
        List<TreeNode> currentLevelNodes = new ArrayList<TreeNode>();
        currentLevelNodes.add(root);
        while(!currentLevelNodes.isEmpty()){
            List<TreeNode> nextLevelNodes = new ArrayList<TreeNode>();
            List<Integer> thisLevelValues = new ArrayList<Integer>();
            for(TreeNode node : currentLevelNodes){
                thisLevelValues.add(node.val);
                if(node.left != null) nextLevelNodes.add(node.left);
                if(node.right != null) nextLevelNodes.add(node.right);
            }
            ans.add(thisLevelValues);
            currentLevelNodes = nextLevelNodes;
        }
        return ans;
        
    }
}
