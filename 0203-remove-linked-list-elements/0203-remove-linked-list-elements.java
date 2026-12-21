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
    public ListNode removeElements(ListNode head, int val) {
        ListNode temp = head;
        ListNode prev = null;
        if(head == null) {
            return head;
        }
        if(head.val == val) {
            while(head!=null && head.val == val) {
            head = head.next;
            }
        }
        temp = head;
        while(temp!=null) {
            if(temp.val == val) {
                prev.next = prev.next.next;
            }
            else{
                prev = temp;
            }
            temp = temp.next;
        }
        
        return head;
    }
}