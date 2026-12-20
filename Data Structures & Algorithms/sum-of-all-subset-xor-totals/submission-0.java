class Solution {
    public int subsetXORSum(int[] nums) {
        int n = nums.length;
        double subsetCount = Math.pow(2,n);
        int sum = 0;
        for(int i=0;i<subsetCount;i++){
            int ans = 0;
            for(int j=0;j<n;j++){
                if((i&(1<<j))!=0){
                    ans^=nums[j];
                }
            }
            sum+=ans;
        }
        return sum;
    }
}