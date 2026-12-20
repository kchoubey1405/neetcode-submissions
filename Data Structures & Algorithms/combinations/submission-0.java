class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        combine(n,k,1,new ArrayList<>(),result);
        return result;
    }
    public void combine(int n, int k ,int ind , List<Integer> curr, List<List<Integer>> result) {
        if(curr.size()==k){
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=ind;i<=n;i++){
            curr.add(i);
            combine(n,k,i+1,curr,result);
            curr.remove(curr.size()-1);
        }
    }
}