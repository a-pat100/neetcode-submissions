/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head == null) return null;
        Node headBkp = head;
        int l = 0;
        while(headBkp!=null){
            headBkp = headBkp.next;l++;
        }
        headBkp = head;
        Node[] original = new Node[l];
        Node[] copy = new Node[l];
        int j= 0;
        while(headBkp!=null){
            original[j] = headBkp;
            Node n = new Node(headBkp.val);
            copy[j] = n;j++;
            headBkp = headBkp.next;
        }
        headBkp = head;
        for(int i = 0 ; i < l-1 ; i++){
            copy[i].next = copy[i+1];
        }

        Map<Node,Integer> map = new HashMap<Node,Integer>();
        for(int i = 0 ; i < l ; i++){
            map.put(original[i],i);
        }

        for(int i = 0 ; i < l ; i++){
            Node org = original[i];
            Node cop = copy[i];
            if(org.random == null) continue;
            int k = map.get(org.random);
            cop.random = copy[k];
        }
        return copy[0];



        
    }
}
