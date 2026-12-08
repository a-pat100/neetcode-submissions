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
    public int minimumOperations(TreeNode root) {
        Queue<TreeNode> queue = new ArrayDeque<TreeNode>();
        if(root == null) return 0;

        queue.offer(root);
        int ans = 0;

        while(queue.size() > 0){

            int size = queue.size();
            int[] arr = new int[size];
            for( int i = 0 ; i < size ; i++){
                TreeNode node = queue.poll();
                arr[i] = node.val;
                if(node.left != null) queue.offer(node.left);
                if(node.right != null) queue.offer(node.right);
            }

            ans+= minOperationsReq(arr);
        }
        return ans;
    }

    public int minOperationsReq(int[] arr){

        int[][] copy = new int[arr.length][2];
        int l = 0;
        for( int i:arr){
            copy[l][0] = i;
            copy[l][1] = l++;
        }

        Arrays.sort(copy,(a,b) -> Integer.compare(a[0],b[0]));

        boolean[] visited = new boolean[arr.length];
        int response = 0;

        for(int i = 0 ; i < arr.length ; i++){
            //no cycle if visisted index or alrady in position
            if(i == copy[i][1] || visited[i]){
                    continue;
            }

            int cycleLength = 0;
            while(!visited[i]){
                visited[i] = true;
                i = copy[i][1];
                cycleLength++;
            }

            response += (cycleLength -1);

        }
        return response;
    }
}
