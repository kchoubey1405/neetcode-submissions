class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int[] subsets = new int[k];
        // Arrays.sort(nums);
        int sum = 0;
        for(int i:nums){
            sum+=i;
        }
        if(sum%k!=0) return false;
        if(canPartitionKSubsets(nums,subsets,nums.length-1,sum/k,k)){
            return true;
        }
        return false;
    }
    public boolean canPartitionKSubsets(int[] nums, int[] subsets , int ind, int target,int k) {
        if(ind<0) return true;
        int curr = nums[ind];
        for(int i=0;i<k;i++){
            if(subsets[i] + curr > target) continue;
            if (i > 0 && subsets[i] == subsets[i - 1]) continue;
            subsets[i]+=curr;
            if(canPartitionKSubsets(nums,subsets,ind-1,target,k)){
                return true;
            }
            subsets[i]-=curr;
        }
        return false;
    }
}