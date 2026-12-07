class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        // return maxSlidingWindowUsingMaxHeap(nums,k);
        return maxSlidingWindowUsingMonotonicDeque(nums,k);
    }

    public int[] maxSlidingWindowUsingMaxHeap(int[] nums,int k){
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int[] arr = new int[nums.length-k+1];
        int index = 0;
        for(int i=0;i<k;i++){
            maxHeap.offer(nums[i]);
        }
        for(int i=k;i<nums.length;i++){
            arr[index++] = maxHeap.peek();
            maxHeap.offer(nums[i]);
            maxHeap.remove(Integer.valueOf(nums[i-k]));
        }
        arr[index] = maxHeap.peek();
        return arr;
    }

    public int[] maxSlidingWindowUsingMonotonicDeque(int[] nums,int k){
        Deque<Integer> q = new ArrayDeque<>();
        int[] result = new int[nums.length-k+1];
        int index = 0;
        for(int i=0;i<nums.length;i++){
            while(!q.isEmpty() && q.peekFirst()<=i-k){
                q.pollFirst();
            }
            while(!q.isEmpty() && nums[q.peekLast()]<=nums[i]){
                q.pollLast();
            }
            q.offer(i);
            if(i>=k-1){
                result[index++] = nums[q.peekFirst()];
            }
        }
        return result;
    }
}
