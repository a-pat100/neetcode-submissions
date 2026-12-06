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
    int diameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        /*
            find the diam of the BT
            diam = len of the longest path between two nodes in a BT
            diam does not necessarily have to pass through the root

            len of path between two nodes in a BT is the total no of edges between the nodes. path should not include the same node twice 

            given the root of the BT, ret the diameter of the tree

                2
            1       3
                        7

            = 3 

            for any node, diam = leftHt + rightHt (ht is the total no of edges from the node to the leaf)
            diam at 2 = leftHt (1) + rightHt(2)
            null nodes (ht = 0)
            diam = max(diam, leftHt+rightHt)
            ret 1+ max(leftHt, rightHt)

        tc: o(N) 
        sc: o(log N) for balanced ; worst case O(N)
        */
        if (root==null)
            return 0;
        
        findHt(root);
        return diameter;
    }

    public int findHt(TreeNode node){
        if(node==null)
            return 0;
        
        int leftHt = findHt(node.left);
        int rightHt = findHt(node.right);
        diameter = Math.max(diameter, leftHt+rightHt);
        return 1+Math.max(leftHt,rightHt);
    }
}
