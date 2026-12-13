class Solution {
    public int findDuplicate(int[] nums) {
        for(int i=0;i<nums.length;i++){
            while(i+1!=nums[i]){
                if(nums[nums[i]-1]==nums[i]){
                    return nums[i];
                }else{
                    int temp = nums[i];
                    int index = nums[i];
                    nums[i] = nums[index-1];
                    nums[index-1] = temp;
                }
            }
        }
        return 0;
    }
}
