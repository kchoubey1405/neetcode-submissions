class Solution {
    public String longestDiverseString(int a, int b, int c) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((i,j)->Integer.compare(j[0],i[0]));
        if(a>0) pq.offer(new int[]{a,'a'});
        if(b>0) pq.offer(new int[]{b,'b'});
        if(c>0) pq.offer(new int[]{c,'c'});
        char[] result = new char[a+b+c];
        StringBuilder sb = new StringBuilder();
        StringBuilder subString = null;
        char prev = 0;
        while(!pq.isEmpty()){
           int[] i = pq.poll();
           int n = sb.length();
           if(n>=2 && sb.charAt(n-1)==i[1] && sb.charAt(n-2)==i[1]){
            if(pq.isEmpty()) break;
            int[] second = pq.poll();
            sb.append((char)second[1]);
            second[0]--;
            if(second[0]>0){
                pq.offer(second);
            }
           }else{
            sb.append((char)i[1]);
            i[0]--;
           }
           if(i[0]>0) pq.offer(i);
        }
        return sb.toString();
    }
}