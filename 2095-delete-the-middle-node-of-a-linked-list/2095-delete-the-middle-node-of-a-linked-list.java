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
    public ListNode deleteMiddle(ListNode head) {
        ListNode fast=head;
        ListNode prev=null;
        ListNode slow=head;
        if(head==null)return null;
        if(head.next==null)return null;
        while(fast.next!=null && slow.next!=null){
            if(fast.next.next!=null){
                fast=fast.next.next;
                prev=slow;
                slow=slow.next;

            }else{
                prev=slow;
                slow=slow.next;
                break;
            }
        }
        prev.next=slow.next;
        return head;
    }
}