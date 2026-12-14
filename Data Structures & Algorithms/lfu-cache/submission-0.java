class LFUCache {
    Map<Integer,Node> cache;
    Map<Integer,LinkedHashSet<Node>> freqMap;
    Node head;
    Node tail;
    int capacity;
    int minFreq = 1;
    public LFUCache(int capacity) {
        cache = new HashMap<>();
        freqMap = new HashMap<>();
        this.capacity = capacity;
        head = new Node(0,0);
        tail = new Node(0,0);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        Node node = cache.get(key);
        if(node==null){
           return -1;
        }else{
            updateFreq(node);
        }
        return node.val;
    }
    
    public void put(int key, int value) {
        if (capacity == 0) return;
        Node node = cache.get(key);
        if(node==null){
            if (cache.size() == capacity) {

            LinkedHashSet<Node> nodes = freqMap.get(minFreq);

            Node removeNode = nodes.iterator().next();

            nodes.remove(removeNode);
            cache.remove(removeNode.key);
            
        }
        Node newNode = new Node(key,value);
            cache.put(key,newNode);
            freqMap.computeIfAbsent(
                1, k -> new LinkedHashSet<>()
            ).add(newNode);

            minFreq = 1;
        }else{
            node.val=value;
            updateFreq(node);
        }
    }
    public void updateFreq(Node node){
        int oldFreq = node.freq;

        LinkedHashSet<Node> nodes = freqMap.get(oldFreq);

        nodes.remove(node);

        if (nodes.isEmpty()) {
            freqMap.remove(oldFreq);

            if (minFreq == oldFreq) {
                minFreq++;
            }
        }

        node.freq++;

        freqMap.computeIfAbsent(
            node.freq, k -> new LinkedHashSet<>()
        ).add(node);
    }
}
class Node{
    int key;
    int val;
    int freq=1;
    Node next;
    Node prev;
    public Node(int key,int val){
        this.key=key;
        this.val=val;
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */