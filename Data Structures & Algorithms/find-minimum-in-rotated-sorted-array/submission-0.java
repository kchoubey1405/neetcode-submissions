class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length-1;
        int res = Integer.MAX_VALUE;
        while(left<=right){
            if(nums[left]<nums[right]){
               res = Math.min(res , nums[left]);
               return res;
            }
            int mid = left +(right-left)/2;
            if(nums[mid]>nums[right]){
                res = Math.min(res , nums[left]);
                left = mid+1;
            }else{
                res = Math.min(res , nums[mid]);
                right = mid-1;
            }
        }
        return res;
    }
}
