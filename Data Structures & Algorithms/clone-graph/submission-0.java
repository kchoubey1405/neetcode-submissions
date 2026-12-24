/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node==null) return null;
        Map<Node,Node> map = new HashMap<>();
        Queue<Node> q = new LinkedList<>();
        Set<Node> visited = new HashSet<>();
        q.offer(node);
        visited.add(node);
        while(!q.isEmpty()){
            Node original = q.poll();
            Node copy=null;
            if(map.containsKey(original)){
                copy=map.get(original);
            }else{
                copy = new Node(original.val);
                map.put(original, copy);
            }
            List<Node> copyNbrList = new ArrayList<>();
            for(Node neighbour:original.neighbors){
                Node copyNbr = null;
                if(map.containsKey(neighbour)){
                    copyNbr=map.get(neighbour);
                }else{
                    copyNbr = new Node(neighbour.val);
                    map.put(neighbour, copyNbr);
                }
                if(!visited.contains(neighbour)){
                    visited.add(neighbour);
                    q.offer(neighbour);
                }
                copyNbrList.add(copyNbr);
            }
            copy.neighbors=copyNbrList;
        }
        return map.get(node);
    }
}