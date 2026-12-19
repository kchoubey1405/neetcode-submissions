class MedianFinder {
    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;
    public MedianFinder() {
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
    }
    
    public void addNum(int num) {
        maxHeap.offer(num);
        if(!minHeap.isEmpty()){
            if(minHeap.peek()<maxHeap.peek()){
                int low = minHeap.poll();
                int high = maxHeap.poll();
                minHeap.offer(high);
                maxHeap.offer(low);
            }
        }
        if(minHeap.size()>maxHeap.size()+1){
                maxHeap.offer(minHeap.poll());
        }
        if(minHeap.size()+1<maxHeap.size()){
            minHeap.offer(maxHeap.poll());
        }
    }
    
    public double findMedian() {
        if(minHeap.size()==maxHeap.size()){
            return (double)(minHeap.peek()+maxHeap.peek())/2;
        }else if(minHeap.size()>maxHeap.size()){
            return minHeap.peek();
        }else{
            return maxHeap.peek();
        }
    }
}
