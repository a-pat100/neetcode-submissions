/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length == 0) return null;
        if(lists.length == 1) return lists[0];
        ListNode ans = null;
        ArrayList<ListNode> s1 = new ArrayList<ListNode>();
        ArrayList<ListNode> s2 = new ArrayList<>(Arrays.asList(lists));

        while(s1.size()!=1 && s2.size()>1){
            s1 = new ArrayList<ListNode>();
            for(int i = 0 ; i < s2.size(); i+=2){
                if(i+1 == s2.size()) {
                    s1.add(s2.get(i));continue;
                }
                s1.add(mergeTwoLists(s2.get(i),s2.get(i+1)));


            }

            s2 = s1;

        }

        return s1.get(0);


    }



    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode ans = new ListNode();
        ListNode head= ans;
        while(list1!= null || list2!=null){
            if(list1 == null){
                while(list2!=null){
                head.next = list2;
                list2 = list2.next;
                head = head.next;
                }
                
                break;
            }
            if(list2 == null){
                while(list1!=null){
                head.next = list1;
                list1 = list1.next;
                head = head.next;}
                break;
            }
            if(list1.val <= list2.val){
                head.next = list1;
                list1 = list1.next;
                head = head.next;
            }else{
                head.next = list2;
                list2 = list2.next;
                head = head.next;
            }
        }
        return ans.next;
    }
}
