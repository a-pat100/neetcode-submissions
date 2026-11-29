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
    public void reorderList(ListNode head) {
        if(head == null || head.next == null) {return;}
        //find mid using fast slow
        ListNode fast = head;
        ListNode mid = head;
        ListNode prev = null;
        while(fast!= null && fast.next!= null){
            prev = mid;
            mid= mid.next;
            fast = fast.next.next;
        }
        //reverse the second half
        prev.next = null;
        mid = reverse(mid);
        //merge alternatively
        ListNode temp = new ListNode();
        ListNode ans = temp;
        while(head!=null && mid!=null){
            if(head!=null){
                ans.next = head;
                head = head.next;
                ans = ans.next;
            }
            if(mid!=null){
                ans.next = mid;
                mid = mid.next;
                ans = ans.next;
            }
        }
        head = temp.next;
    }

    ListNode reverse(ListNode head){
        if(head== null || head.next == null) return head;
        ListNode prev = null;
        ListNode next = null;
        
        while(head!=null){
            next = head.next;
            head.next=prev;

            prev = head;
            head = next;  
        }
        return prev;

    }

}
