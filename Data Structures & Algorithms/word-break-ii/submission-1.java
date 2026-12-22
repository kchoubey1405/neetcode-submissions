class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        List<String> result = new ArrayList<>();
        wordBreak(s,"",wordDict,result);
        return result;
        
    }

    public void wordBreak(String s, String ans, List<String> wordDict, List<String> result) {
        if(s.length()==0){
            result.add(ans.trim());
            return;
        }
        for(int i=0;i<s.length();i++){
            String left = s.substring(0,i+1);
            if(wordDict.contains(left)){
                String right = s.substring(i+1);
                wordBreak(right,ans+left+ " ",wordDict,result);
            }
        }
    }
}