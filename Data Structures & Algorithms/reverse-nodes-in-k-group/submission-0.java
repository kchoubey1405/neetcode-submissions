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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode curr = head;
        int start = 1;
        int end = start+k-1;
        while(curr!=null){
            ListNode temp = findKthNode(head,end);
            if(temp!=null){
                head = reverseBetween(head,start,end);
                start = end+1;
                end = start+k-1;
            }
            curr=temp;
        }
        return head;
    }
    public ListNode findKthNode(ListNode head, int k){
        ListNode curr = head;
        while(curr!=null && k>1){
            k--;
            curr=curr.next;
        }
        return curr;
    }
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        ListNode curr = head;
        for(int i=1;i<left;i++){
            prev = curr;
            curr = curr.next;
        }
        for(int i=left;i<right;i++){
            ListNode temp = curr.next;
            curr.next = temp.next;
            temp.next = prev.next;
            prev.next = temp;
        }
        return dummy.next;
    }
}
