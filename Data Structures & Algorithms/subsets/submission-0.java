class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        double subsetCount = Math.pow(2,n);
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subList = null;
        int sum = 0;
        for(int i=0;i<subsetCount;i++){
            subList = new ArrayList<>();
            for(int j=0;j<n;j++){
                if((i&(1<<j))!=0){
                    subList.add(nums[j]);
                }
            }
            result.add(subList);
        }
        return result;
    }
}
