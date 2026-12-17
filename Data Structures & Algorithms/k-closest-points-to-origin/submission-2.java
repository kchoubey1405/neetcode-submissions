class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> Double.compare(
        Math.sqrt(Math.pow(b[0], 2) + Math.pow(b[1], 2)),
        Math.sqrt(Math.pow(a[0], 2) + Math.pow(a[1], 2))
    ));
        for(int i=0;i<points.length;i++){
            q.offer(points[i]);
            if(q.size()>k){
                q.poll();
            }
        }
        int[][] result = new int[q.size()][2];
        int index = 0;
        while(!q.isEmpty()){
            result[index++] = q.poll();
        }
        return result;
    }
}
