class Solution {
    int right = 0;
    public int splitArray(int[] nums, int k) {
        int left = findMax(nums);
        while(left<=right){
            int mid = left + (right-left)/2;
            long total = numOfSubarraysWithSum(nums ,mid);
            if(total<=k){
                right = mid-1;
            }else{
                left = mid+1;
            }
        }
        return left;
        
    }

    public int findMax(int[] nums){
        int max = 0;
        for(int i:nums){
            max = Math.max(max,i);
            right+=i;
        }
        return max;
    }

    public long numOfSubarraysWithSum(int[] nums , int mid){
        int count = 1;
        int sum = 0;

    for (int i : nums) {
        if (sum + i > mid) {
            count++;
            sum = 0;
        }

        sum += i;
    }

    return count;
    }
}