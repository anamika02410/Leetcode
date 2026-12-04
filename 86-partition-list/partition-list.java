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
    public ListNode partition(ListNode head, int x) {
        ListNode partition1=new ListNode(0);
        ListNode partition2=new ListNode(0);
        ListNode slow=head;
        ListNode temp1=partition1;
        ListNode temp2=partition2;
        while(slow!=null){
            if(slow.val<x){
                temp1.next=slow;
                temp1=temp1.next;
            }
            else{
                temp2.next=slow;
                temp2=temp2.next;
            }
            slow=slow.next;
        }
        temp2.next=null;
        temp1.next=partition2.next;
        return partition1.next;

    }
}