class KthLargest {
    PriorityQueue<Integer> q;
    int k;
    public KthLargest(int k, int[] nums) {
        q = new PriorityQueue<>();
        for(int i:nums){
            q.offer(i);
            if(q.size()>k){
            q.poll();
        }
        }
        this.k=k;
    }
    
    public int add(int val) {
        q.offer(val);
        if(q.size()>k){
            q.poll();
        }
        return q.peek();
    }
}
