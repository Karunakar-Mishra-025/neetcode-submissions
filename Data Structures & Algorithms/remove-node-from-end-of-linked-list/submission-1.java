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
        if(head==null) return head;
        
        int length=1;
        ListNode temp=head;
        while(temp.next!=null){
            length++;
            temp=temp.next;
        }
        if(length == n) {
            return head.next;
        }
        int target=length-n;
        int i=0;
        temp=head;
        while(i<target-1) {
            temp=temp.next;
            i++;
        }
        temp.next=temp.next.next;
        return head;
    }
}
