/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
}
*/

class Solution {
        ArrayList<Integer> ans;
    public List<Integer> postorder(Node root) {
    
        ans = new ArrayList<Integer>();
        navigate(root);
        return ans;
    }

    public void navigate(Node root){
        if(root  == null) return;
        for(Node node : root.children){
            navigate(node);
        }
        this.ans.add(root.val);
    }
}