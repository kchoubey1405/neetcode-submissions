class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        subsets(nums,0,new ArrayList<>(),result);
        return result;
    }
    public void subsets(int[] nums , int ind,List<Integer> curr , List<List<Integer>> result){
        result.add(new ArrayList<>(curr));
        for(int i=ind;i<nums.length;i++){
            if(i!=ind && nums[i]==nums[i-1]) continue;
            curr.add(nums[i]);
            subsets(nums,i+1,curr,result);
            curr.remove(curr.size()-1);
        }
    }
}
