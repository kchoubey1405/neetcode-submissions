class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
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
}
