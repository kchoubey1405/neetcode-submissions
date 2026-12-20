class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        combinationSum(nums,target,0,new ArrayList<>(),result);
        return result;
    }
    public void combinationSum(int[] nums, int target , int ind , List<Integer> curr, List<List<Integer>> result) {
        if(ind==nums.length){
            if(target==0){
                result.add(new ArrayList<>(curr));
            }
            return;
        }
        if(nums[ind]<=target){
            curr.add(nums[ind]);
            combinationSum(nums,target-nums[ind],ind,curr,result);
            curr.remove(curr.size()-1);
        }
        combinationSum(nums,target,ind+1,curr,result);
    }
}
