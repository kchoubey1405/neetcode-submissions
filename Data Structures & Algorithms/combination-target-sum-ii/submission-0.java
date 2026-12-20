class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        combinationSum2(candidates,target,0,new ArrayList<>(),result);
        return result;
    }
    public void combinationSum2(int[] nums, int target , int ind , List<Integer> curr, List<List<Integer>> result) {
        if(target==0){
                result.add(new ArrayList<>(curr));
                return;
            }
        for(int i = ind;i<nums.length;i++){
            if(i>ind && nums[i]==nums[i-1]) continue;
            if(nums[i]>target) break;
            curr.add(nums[i]);
            combinationSum2(nums,target-nums[i],i+1,curr,result);
            curr.remove(curr.size()-1);
        }
    }
}
