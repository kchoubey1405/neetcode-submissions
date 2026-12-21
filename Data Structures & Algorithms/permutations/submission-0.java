class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        permute(nums,new ArrayList<>(), result);
        return result;
    }
    public void permute(int[] nums , List<Integer> curr , List<List<Integer>> result) {
        if(curr.size()==nums.length){
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(curr.contains(nums[i])) continue;
            curr.add(nums[i]);
            permute(nums,curr, result);
            curr.remove(curr.size()-1);
        }
    }
}
