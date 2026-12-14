class LRUCache {
    Map<Integer,Node> cache;
    Node head;
    Node tail;
    int capacity;
    public LRUCache(int capacity) {
        cache = new HashMap<>();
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
            moveToFront(node);
        }
        return node.val;
    }
    
    public void put(int key, int value) {
        Node node = cache.get(key);
        if(node==null){
            Node newNode = new Node(key,value);
            cache.put(key,newNode);
            addToFront(newNode);
            if(cache.size()>capacity){
                Node lru = tail.prev;
                removeNode(lru);
                cache.remove(lru.key);
            }
        }else{
            node.val=value;
            moveToFront(node);
        }
    }

    public void moveToFront(Node node){
        removeNode(node);
        addToFront(node);
    }
    public void addToFront(Node node){
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }
    public void removeNode(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
}
class Node{
    int key;
    int val;
    Node next;
    Node prev;
    public Node(int key,int val){
        this.key=key;
        this.val=val;
    }
}
