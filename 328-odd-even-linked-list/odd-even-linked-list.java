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
    public ListNode oddEvenList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode temp=head;
        ListNode fast=head;
       ListNode slow=head.next;
       ListNode evenhead=slow;
        while(fast!=null && fast.next!=null && fast.next.next!=null){
            fast=fast.next.next;
            temp.next=fast;
            temp=temp.next;
            slow.next=fast.next;
            slow=slow.next;
        }
        temp.next=evenhead;
        return head;
    }
}