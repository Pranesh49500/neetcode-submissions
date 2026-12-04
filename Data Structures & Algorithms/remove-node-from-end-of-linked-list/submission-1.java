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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp=head;
        int cnt=1;
        while(temp.next!=null){
            temp=temp.next;
            cnt++;
        }
        int target=cnt-n;
        if(target == 0) {
            return head.next;
        }
        temp=head;
        for(int i=0;i<target-1;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;

        return head;
    }
}
