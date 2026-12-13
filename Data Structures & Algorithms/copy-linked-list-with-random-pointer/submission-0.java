/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Map<Node,Node> map = new HashMap<>();
        Node curr = head;
        while(curr!=null){
            Node node = new Node(curr.val);
            map.put(curr,node);
            curr=curr.next;
        }
        curr = head;
        Node dummy = new Node(0);
        Node prev = dummy;
        prev.next = map.get(curr);
        prev=prev.next;
        while(curr!=null){
            prev.next = map.get(curr.next);
            prev.random = map.get(curr.random);
            prev=prev.next;
            curr=curr.next;
        }
        return dummy.next;
    }
}
