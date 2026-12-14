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
    public ListNode mergeKLists(ListNode[] lists) {
        int k = lists.length;
        if(k==0) return null;
        int interval =1;
        while(interval<k){
            for(int i=0;i+interval<k;i+=interval*2){
                lists[i] = mergeTwoLists(lists[i],lists[i+interval]);
            }
            interval*=2;
        }
        return lists[0];
    }
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode prev = dummy;
        while(list1!=null && list2!=null){
            if(list1.val<list2.val){
                prev.next = list1;
                list1=list1.next;
            }else{
                prev.next = list2;
                list2=list2.next;
            }
            prev = prev.next;
        }
        if(list1!=null){
            prev.next=list1;
        }else {
            prev.next=list2;
        }
        return dummy.next;
    }
}
