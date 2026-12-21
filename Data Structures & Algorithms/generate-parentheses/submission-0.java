class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        generateParenthesis(n,0,0,new StringBuilder(),result);
        return result;
    }
    public void generateParenthesis(int n,int c, int o, StringBuilder sb , List<String> result ) {
        if(o==n && c==n){
            result.add(sb.toString());
            return;
        }
        if(o<n){
            generateParenthesis(n,c,o+1,sb.append("("),result);
            sb.deleteCharAt(sb.length()-1);
        }
        if(o>c){
            generateParenthesis(n,c+1,o,sb.append(")"),result);
            sb.deleteCharAt(sb.length()-1);
        }
        
    }
}
