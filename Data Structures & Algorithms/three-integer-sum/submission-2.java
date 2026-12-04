class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            Set<Integer> set = new HashSet<>();
            for(int j=i+1;j<nums.length;j++){
                int sum = nums[i]+nums[j];
                if(set.contains(0-sum)){
                    List<Integer> triplet = new ArrayList<>(List.of(-sum, nums[i], nums[j]));
Collections.sort(triplet);
result.add(triplet);
                }
                set.add(nums[j]);
            }
        }
        return new ArrayList<>(result);
    }
}
