class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode groupPrev = dummy;

        while (true) {

            ListNode kth = groupPrev;

            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }

            if (kth == null) break;

            ListNode curr = groupPrev.next;

            for (int i = 1; i < k; i++) {

                ListNode temp = curr.next;

                curr.next = temp.next;
                temp.next = groupPrev.next;
                groupPrev.next = temp;
            }

            groupPrev = curr;
        }

        return dummy.next;
    }
}