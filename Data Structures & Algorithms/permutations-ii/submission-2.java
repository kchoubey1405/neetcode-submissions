class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean used[] = new boolean[nums.length];
        Arrays.sort(nums);
        permute(nums,new ArrayList<>(), result,used);
        return result;
    }
    public void permute(int[] nums , List<Integer> curr , List<List<Integer>> result, boolean[] used) {
        if(curr.size()==nums.length && !result.contains(curr)){
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(used[i]) continue;
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                continue;
            }
            used[i] = true;
            curr.add(nums[i]);
            permute(nums,curr, result,used);
            used[i] = false;
            curr.remove(curr.size()-1);
        }
    }
}