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
        ListNode dummy= new ListNode(0);
        dummy.next=head;
        ListNode leftNode=dummy;
        ListNode rightNode=head;
    
        for(int i=1;i<left;i++)
            leftNode=leftNode.next;
    
        ListNode head1=leftNode.next;
        for(int i=1;i<right;i++)
            rightNode=rightNode.next;
        
        ListNode rem=rightNode.next;
        rightNode.next=null;

        ListNode prev=null;
        ListNode curr=head1;

        while(curr!=null){
            ListNode next= curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        leftNode.next=prev;
        head1.next=rem;

        return dummy.next;
        
    }
}