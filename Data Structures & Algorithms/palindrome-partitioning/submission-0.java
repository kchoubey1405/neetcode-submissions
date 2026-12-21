class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        partition(s,0,new ArrayList<>(),result);
        return result;
    }
    public void partition(String s , int ind , List<String> curr, List<List<String>> result) {
        if(ind==s.length()){
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=ind;i<s.length();i++){
            String str = s.substring(ind,i+1);
            if(isPalindrom(str)){
                curr.add(str);
                partition(s,i+1,curr,result);
                curr.remove(curr.size()-1);
            }
        }
    }

    public boolean isPalindrom(String s){
        int left = 0;
        int right = s.length()-1;
        while(left<=right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
