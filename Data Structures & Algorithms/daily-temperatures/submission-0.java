class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int index=0;
        int[] result = new int[temperatures.length];
        Deque<Integer> q = new ArrayDeque<>();
        for(int i = 0;i<temperatures.length;i++){
            while(!q.isEmpty() && temperatures[i]>temperatures[q.peekLast()]){
                index = q.pollLast();
                result[index] = i-index;
            }
            q.offer(i);
        }
        return result;
    }
}
