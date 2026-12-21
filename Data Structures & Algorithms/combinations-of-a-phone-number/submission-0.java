class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if(digits.length()==0) return result;
        String[] words = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        letterCombinations(digits,0,new StringBuilder(),result,words);
        return result;
    }

    public void letterCombinations(String digits,int ind,StringBuilder sb , List<String> result, String[] words) {
        if(ind==digits.length()){
            result.add(sb.toString());
            return;
        }
        String curr = words[digits.charAt(ind)-'0'];
        for(int i=0;i<curr.length();i++){
            sb.append(curr.charAt(i));
            letterCombinations(digits,ind+1,sb,result,words);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}
