class Solution {
    public int leastInterval(char[] tasks, int n) {
        int count=0;
        PriorityQueue<int[]> h = new PriorityQueue<>((a,b)-> Integer.compare(b[0],a[0]));
        Queue<int[]> q = new LinkedList<>();
        int freq[]=new int[26];
        for(char c:tasks){
            freq[c-'A']++;
        }
        for(int i:freq){
            if(i>0){
                h.offer(new int[]{i,0});
            }
        }
        while(!q.isEmpty() || !h.isEmpty()){
            count++;
            if(!h.isEmpty()){
                int[] task = h.poll();
                task[0]--;
                if(task[0]>0){
                    task[1]=count+n;
                    q.offer(task);
                }
            }
            if(!q.isEmpty() && q.peek()[1]==count){
                h.offer(q.poll());
            }
        }
        return count;
    }
}
