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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(left==right){
            return head;
        }
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode slow=dummy;
        ListNode fast=null;
        ListNode temp1=null;
        ListNode temp2=null;
        ListNode prev=null;
        for(int i=1;i<left;i++){
            slow=slow.next;
        }
        prev=slow;
        temp1=prev.next;
        temp2=temp1.next;
        for(int i=0;i<right-left;i++){
            fast=temp2.next;
            temp2.next=prev.next;
         prev.next=temp2;
         temp1.next=fast;
        temp2=fast;
        }
        return dummy.next;
        
    }
}