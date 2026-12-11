class Solution {
    int right = 0;
    public int shipWithinDays(int[] weights, int days) {
       int left = findMax(weights);
        while(left<=right){
            int mid = left + (right-left)/2;
            long total = totalWeightCapacity(weights ,mid);
            if(total<=days){
                right = mid-1;
            }else{
                left = mid+1;
            }
        }
        return left;
    }

    public int findMax(int[] weights){
        int max = 0;
        for(int i:weights){
            max = Math.max(max,i);
            right+=i;
        }
        return max;
    }
    public long totalWeightCapacity(int[] weights , int capacity){
        int days = 1;
    int currentWeight = 0;

    for (int weight : weights) {
        if (currentWeight + weight > capacity) {
            days++;
            currentWeight = 0;
        }

        currentWeight += weight;
    }

    return days;
    }
}