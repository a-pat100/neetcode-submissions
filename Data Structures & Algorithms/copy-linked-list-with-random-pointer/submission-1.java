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
        
        List<Node> list = new ArrayList<Node>();
        List<Node> list2 = new ArrayList<Node>();
        Map<Node,Integer> map = new HashMap<Node,Integer>();
        Node prev = null;
        int j = 0;
        while(head!=null){
            list.add(head);
            Node copy =  new Node(head.val);
            map.put(head,j++);
            list2.add(copy);
            if(prev!=null){
                prev.next  = copy;
            }
            prev = copy;
            head = head.next;
        }


        

        for(int i = 0 ; i < j ; i++){
            Node org = list.get(i);
            Node cop = list2.get(i);
            if(org.random == null) continue;
            int k = map.get(org.random);
            cop.random = list2.get(k);
        }
        return list2.get(0);



        
    }
}
