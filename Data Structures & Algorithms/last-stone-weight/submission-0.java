class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> q = new PriorityQueue<>(Comparator.reverseOrder());
        int w = 0;
        for(int i=0;i<stones.length;i++){
            q.offer(stones[i]);
        }
        while(q.size()>1){
            int a = q.poll();
            int b = q.poll();
            if(b<a){
                q.offer(a-b);
            }else if(a==b){
                continue;
            }
        }
        return q.isEmpty()?0:q.poll();
    }
}
